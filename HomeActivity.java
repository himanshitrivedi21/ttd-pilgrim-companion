package com.example.ttdpilgrimcompanion;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        try {
            if (getSupportActionBar() != null) {
                getSupportActionBar().hide();
            }
        } catch (Exception ignored) {
        }

        setContentView(R.layout.activity_home);

        String name = getSharedPreferences(
                "TTD_PREFS",
                MODE_PRIVATE
        ).getString("user_name", "Pilgrim");

        TextView greeting = findViewById(R.id.tvGreeting);
        greeting.setText("🙏 Swagatham, " + name);

        getOnBackPressedDispatcher().addCallback(
                this,
                new OnBackPressedCallback(true) {
                    @Override
                    public void handleOnBackPressed() {
                        finishAffinity();
                    }
                }
        );

        findViewById(R.id.btnSettings).setOnClickListener(v ->
                startActivity(new Intent(this, SettingsActivity.class))
        );

        findViewById(R.id.tileQueue).setOnClickListener(v ->
                go(MainActivity.class)
        );

        findViewById(R.id.tilePlaces).setOnClickListener(v ->
                go(PlacesActivity.class)
        );

        findViewById(R.id.tileRooms).setOnClickListener(v ->
                go(RoomsActivity.class)
        );

        findViewById(R.id.tileMedical).setOnClickListener(v ->
                go(MedicalActivity.class)
        );

        findViewById(R.id.tileTalk).setOnClickListener(v ->
                go(TalkActivity.class)
        );

        findViewById(R.id.tileGuide).setOnClickListener(v ->
                go(GuideActivity.class)
        );

        findViewById(R.id.tileFood).setOnClickListener(v ->
                go(FoodActivity.class)
        );

        findViewById(R.id.tileTransport).setOnClickListener(v ->
                go(TransportActivity.class)
        );

        findViewById(R.id.tileDarshan).setOnClickListener(v ->
                go(DarshanActivity.class)
        );

        findViewById(R.id.tileSos).setOnClickListener(v ->
                open(
                        "🆘",
                        "EMERGENCY SOS",
                        "Emergency help",
                        "🚨 IMPORTANT NUMBERS\n\n" +
                                "Ambulance: 108\n" +
                                "Police: 100\n" +
                                "Fire: 101\n\n" +

                                "👶 LOST PERSON\n\n" +
                                "Contact the nearest TTD volunteer or police officer.\n" +
                                "Remember your queue compartment and nearby landmark.\n\n" +

                                "🏥 MEDICAL HELP\n\n" +
                                "Go to the nearest hospital or call an ambulance immediately.",

                        "108",
                        "🚑 CALL AMBULANCE",
                        "100",
                        "👮 CALL POLICE"
                )
        );
    }

    private void go(Class<?> activityClass) {
        startActivity(new Intent(this, activityClass));
    }

    private void open(
            String icon,
            String title,
            String subtitle,
            String content,
            String call1,
            String call1Label,
            String call2,
            String call2Label
    ) {
        Intent intent = new Intent(this, InfoActivity.class);

        intent.putExtra("icon", icon);
        intent.putExtra("title", title);
        intent.putExtra("subtitle", subtitle);
        intent.putExtra("content", content);

        if (call1 != null) {
            intent.putExtra("call1", call1);
            intent.putExtra("call1Label", call1Label);
        }

        if (call2 != null) {
            intent.putExtra("call2", call2);
            intent.putExtra("call2Label", call2Label);
        }

        startActivity(intent);
    }
}