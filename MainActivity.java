package com.example.ttdpilgrimcompanion;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final String BASE_URL = "https://ttd-apii.onrender.com/api";

    private TextView tvTime, tvQueueStart, tvWaitNow, tvCrowd;
    private TextView tvFree, tvSsd, tv300, tvStats, tvOutdoor;
    private TextView tvRoute, tvBestTime, tvHourly;
    private TextView lblQueueStart, lblYourWait, lblTickets, lblStats;
    private TextView lblOutdoor, lblRoute, lblBest;
    private Button btnInQueue, btnRefresh;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try { if (getSupportActionBar() != null) getSupportActionBar().hide(); } catch (Exception ignored) {}

        Lang.init(this);
        setContentView(R.layout.activity_main);

        tvTime        = findViewById(R.id.tvTime);
        tvQueueStart  = findViewById(R.id.tvQueueStart);
        tvWaitNow     = findViewById(R.id.tvWaitNow);
        tvCrowd       = findViewById(R.id.tvCrowd);
        tvFree        = findViewById(R.id.tvFree);
        tvSsd         = findViewById(R.id.tvSsd);
        tv300         = findViewById(R.id.tv300);
        tvStats       = findViewById(R.id.tvStats);
        tvOutdoor     = findViewById(R.id.tvOutdoor);
        tvRoute       = findViewById(R.id.tvRoute);
        tvBestTime    = findViewById(R.id.tvBestTime);
        tvHourly      = findViewById(R.id.tvHourly);
        lblQueueStart = findViewById(R.id.lblQueueStart);
        lblYourWait   = findViewById(R.id.lblYourWait);
        lblTickets    = findViewById(R.id.lblTickets);
        lblStats      = findViewById(R.id.lblStats);
        lblOutdoor    = findViewById(R.id.lblOutdoor);
        lblRoute      = findViewById(R.id.lblRoute);
        lblBest       = findViewById(R.id.lblBest);
        btnInQueue    = findViewById(R.id.btnInQueue);
        btnRefresh    = findViewById(R.id.btnRefresh);

        applyLanguage();

        btnRefresh.setOnClickListener(v -> loadAllData());
        btnInQueue.setOnClickListener(v -> showPositionPicker());
        findViewById(R.id.btnHeatmap).setOnClickListener(v ->
                openWeb("https://ttd-apii.onrender.com/dashboard", "🗺️ Live Compartment Heatmap"));

        loadAllData();
    }

    private void openWeb(String url, String title) {
        android.content.Intent i = new android.content.Intent(this, WebViewActivity.class);
        i.putExtra("url", url);
        i.putExtra("title", title);
        startActivity(i);
    }

    private void applyLanguage() {
        lblQueueStart.setText(Lang.t("queue_start"));
        lblYourWait.setText(Lang.t("your_wait"));
        lblTickets.setText(Lang.t("ticket_waits"));
        lblStats.setText(Lang.t("stats"));
        lblOutdoor.setText(Lang.t("outdoor"));
        lblRoute.setText(Lang.t("route"));
        lblBest.setText(Lang.t("best"));
        btnInQueue.setText(Lang.t("in_queue"));
        btnRefresh.setText(Lang.t("refresh"));
    }

    interface Callback {
        void onSuccess(JSONObject json) throws Exception;
        void onError(String error);
    }

    private void fetchJSON(String endpoint, Callback cb) {
        new Thread(() -> {
            try {
                URL url = new URL(BASE_URL + endpoint);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setConnectTimeout(15000);
                conn.setReadTimeout(15000);

                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) sb.append(line);
                reader.close();

                JSONObject json = new JSONObject(sb.toString());
                runOnUiThread(() -> {
                    try { cb.onSuccess(json); }
                    catch (Exception e) { showError("Parse: " + e.getMessage()); }
                });
            } catch (Exception e) {
                String msg = e.getMessage();
                runOnUiThread(() -> cb.onError(msg));
            }
        }).start();
    }

    private void loadAllData() {
        tvTime.setText(Lang.t("loading"));
        loadLive();
        loadForecast();
    }

    private void loadLive() {
        fetchJSON("/live", new Callback() {
            @Override
            public void onSuccess(JSONObject j) throws Exception {
                tvTime.setText(Lang.t("live") + " • " + j.getString("timestamp"));
                tvQueueStart.setText(j.getString("queue_starts_at"));
                tvWaitNow.setText(j.getString("wait_if_join_now"));

                JSONObject waits = j.getJSONObject("wait_times");
                tvFree.setText("🔴 " + Lang.t("free") + ":  " + waits.getString("free_darshan"));
                tvSsd.setText("🟡 " + Lang.t("ssd") + ":  " + waits.getString("ssd_token"));
                tv300.setText("🟢 " + Lang.t("rs300") + ":  " + waits.getString("rs300"));

                JSONObject status = j.getJSONObject("crowd_status");
                tvCrowd.setText(status.getString("emoji") + " " + status.getString("label"));

                JSONObject weather = j.getJSONObject("weather");
                int temp = weather.optInt("temperature", 0);
                String tempText = (temp == 0) ? "--" : String.valueOf(temp);

                tvStats.setText(
                        "👥 " + formatNum(j.getInt("pilgrims_waiting")) + " pilgrims in VQC\n"
                                + "✅ " + formatNum(j.getInt("darshan_completed")) + " darshan done\n"
                                + "🚪 Compartments: " + j.getInt("active_compartments") + "/" + j.getInt("total_compartments") + "\n"
                                + "🌡️ " + tempText + "°C");

                JSONObject od = j.getJSONObject("outdoor");
                String silaLine = od.getBoolean("silathoranam_open")
                        ? "🌿 Silathoranam: " + formatNum(od.getInt("silathoranam_fill")) + " 🚨 EXTREME DAY!"
                        : "🌿 Silathoranam: CLOSED (extreme days only)";

                tvOutdoor.setText(
                        "Total in system: " + formatNum(od.getInt("total_in_system")) + "\n"
                                + "🏢 Inside VQC: " + formatNum(od.getInt("inside_vqc")) + "\n"
                                + "🌿 Outdoor line: " + formatNum(od.getInt("outside_line")) + "\n\n"
                                + segmentLine("📍 Krishnateja", od.getInt("krishnateja_fill")) + "\n"
                                + segmentLine("⭕ Octopus", od.getInt("octopus_fill")) + "\n"
                                + silaLine);

                JSONArray route = j.getJSONArray("journey_route");
                StringBuilder r = new StringBuilder();
                for (int i = 0; i < route.length(); i++) {
                    if (i > 0) r.append("\n        ↓\n");
                    r.append(route.getString(i));
                }
                tvRoute.setText(r.toString());
            }

            @Override
            public void onError(String error) {
                tvTime.setText(Lang.t("offline"));
                showError("Cannot reach API!\n" + error + "\n\nCheck internet & try Refresh");
            }
        });
    }

    private String formatNum(int n) { return String.format(Locale.US, "%,d", n); }

    private String segmentLine(String name, int people) {
        return people > 0 ? name + ": " + formatNum(people) + " ✅" : name + ": 0 (beyond queue tail)";
    }

    private void loadForecast() {
        fetchJSON("/forecast", new Callback() {
            @Override
            public void onSuccess(JSONObject j) throws Exception {
                JSONObject best = j.getJSONObject("best_time");
                tvBestTime.setText("⭐ " + best.getString("time") + "  →  " + best.getString("wait"));

                JSONArray hourly = j.getJSONArray("hourly");
                StringBuilder h = new StringBuilder();
                for (int i = 0; i < hourly.length(); i++) {
                    JSONObject slot = hourly.getJSONObject(i);
                    JSONObject st = slot.getJSONObject("status");
                    h.append(st.getString("emoji")).append(" ")
                            .append(slot.getString("time")).append(" = ")
                            .append(slot.getString("wait")).append("\n");
                }
                tvHourly.setText(h.toString());
            }

            @Override
            public void onError(String error) { tvBestTime.setText("--"); }
        });
    }

    private void showPositionPicker() {
        fetchJSON("/journey", new Callback() {
            @Override
            public void onSuccess(JSONObject j) throws Exception {
                JSONArray positions = j.getJSONArray("valid_positions");
                final String[] names = new String[positions.length()];
                final String[] ids = new String[positions.length()];
                for (int i = 0; i < positions.length(); i++) {
                    JSONObject p = positions.getJSONObject(i);
                    names[i] = p.getString("name");
                    ids[i] = p.getString("id");
                }
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("📍 " + j.getString("queue_tail"))
                        .setItems(names, (d, which) -> loadMyJourney(ids[which], names[which]))
                        .setNegativeButton("Cancel", null)
                        .show();
            }

            @Override
            public void onError(String error) { showError(error); }
        });
    }

    private void loadMyJourney(String locationId, String locationName) {
        fetchJSON("/journey?location=" + locationId, new Callback() {
            @Override
            public void onSuccess(JSONObject j) throws Exception {
                JSONArray route = j.getJSONArray("route_forward");
                StringBuilder r = new StringBuilder();
                for (int i = 0; i < route.length(); i++) {
                    if (i > 0) r.append("\n  ↓\n");
                    r.append(route.getString(i));
                }
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("⏳ " + locationName)
                        .setMessage("⏱️ " + j.getString("remaining_wait") + "\n\n" + r)
                        .setPositiveButton("🙏 OK", null)
                        .show();
            }

            @Override
            public void onError(String error) { showError(error); }
        });
    }

    private void showError(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
    }
}