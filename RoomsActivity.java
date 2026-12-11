package com.example.ttdpilgrimcompanion;


import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class RoomsActivity extends AppCompatActivity {

    private static final String TTD_ROOMS_URL =
            "https://ttdevasthanams.ap.gov.in/home/dashboard";
    private static final String CRO_NUMBER = "08772277777";

    // {section, emoji, name, location, price, what you get, tag, tagColor}
    private static final String[][] ROOMS = {
            {"⛰️ TIRUMALA (On the Hill)", null},
            {null, "🛏️", "Free Dormitory", "Vaikuntam Complex II & PAC",
                    "FREE", "Bed + locker • Common bath • Max 24 hrs", "FREE", "#00CC66"},
            {null, "🏠", "Non-AC Room", "Rambagicha, Nandakam, Madhavam guest houses",
                    "₹50 – ₹300 / day", "2–4 beds • Attached bath • Hot water", "CHEAPEST", "#FFD700"},
            {null, "❄️", "AC Room", "Sri Padmavathi, Varahaswamy guest houses",
                    "₹500 – ₹1000 / day", "AC • TV • Attached bath • Near temple", "POPULAR", "#FF8C00"},
            {null, "👑", "Suite / Cottage", "Kaustubham, Rambagicha VIP",
                    "₹1500 – ₹3000 / day", "Family cottage • Kitchen • Parking", "FAMILY", "#CC88FF"},
            {"🏙️ TIRUPATI (Down the Hill)", null},
            {null, "🏢", "Vishnu Nivasam", "Opposite Railway Station",
                    "₹100 – ₹800 / day", "700+ rooms • AC & Non-AC • 24h check-in", "24 HRS", "#00CC66"},
            {null, "🏢", "Srinivasam Complex", "Near Bus Stand",
                    "₹100 – ₹700 / day", "Big complex • Dormitory too • SSD counter here", "SSD TOKEN", "#FFD700"},
            {null, "🏢", "Madhavam", "Near Alipiri (footpath start)",
                    "₹200 – ₹900 / day", "Best for footpath walkers • Early check-out ok", "WALKERS", "#FF8C00"},
            {null, "🏨", "Private Hotels", "Alipiri Rd, Railway Station Rd",
                    "₹500 – ₹5000", "Instant booking on apps • No TTD rules", "INSTANT", "#CC88FF"},
    };

    private int dp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try { if (getSupportActionBar() != null) getSupportActionBar().hide(); } catch (Exception ignored) {}
        setContentView(R.layout.activity_rooms);
        dp = (int) getResources().getDisplayMetrics().density;

        // LIVE availability → official portal inside app (WebViewActivity), fallback browser
        findViewById(R.id.btnLive).setOnClickListener(v -> {
            try {
                Intent i = new Intent(this, WebViewActivity.class);
                i.putExtra("url", TTD_ROOMS_URL);
                i.putExtra("title", "TTD Room Availability");
                startActivity(i);
            } catch (Exception e) {
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(TTD_ROOMS_URL)));
            }
        });

        findViewById(R.id.btnCro).setOnClickListener(v ->
                startActivity(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + CRO_NUMBER))));

        LinearLayout c = findViewById(R.id.roomsContainer);
        for (String[] r : ROOMS) {
            if (r[1] == null) c.addView(header(r[0]));
            else c.addView(card(r));
        }
        c.addView(tipsCard());
    }

    private TextView header(String s) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextColor(Color.parseColor("#FFD700")); t.setTextSize(14);
        t.setTypeface(null, Typeface.BOLD); t.setLetterSpacing(0.1f);
        t.setPadding(6 * dp, 12 * dp, 6 * dp, 12 * dp);
        return t;
    }

    private CardView card(String[] r) {
        CardView card = baseCard("#0D0D2B");
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setPadding(18 * dp, 18 * dp, 18 * dp, 18 * dp);

        TextView emoji = new TextView(this);
        emoji.setText(r[1]); emoji.setTextSize(34);
        emoji.setPadding(0, 0, 16 * dp, 0);
        row.addView(emoji);

        LinearLayout col = new LinearLayout(this);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1f));

        // name + tag
        LinearLayout top = new LinearLayout(this);
        top.setOrientation(LinearLayout.HORIZONTAL);
        TextView name = txt(r[2], "#FFFFFF", 16, true);
        name.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1f));
        top.addView(name);
        TextView tag = txt(r[6], "#050510", 9, true);
        tag.setBackgroundColor(Color.parseColor(r[7]));
        tag.setPadding(8 * dp, 2 * dp, 8 * dp, 2 * dp);
        top.addView(tag);
        col.addView(top);

        col.addView(pad(txt("📍 " + r[3], "#888899", 12, false), 4));
        col.addView(pad(txt(r[4], "#FF8C00", 18, true), 8));
        col.addView(pad(txt("✓ " + r[5], "#BBBBDD", 12, false), 4));

        row.addView(col);
        card.addView(row);
        return card;
    }

    private CardView tipsCard() {
        CardView card = baseCard("#0A1A0A");
        LinearLayout col = new LinearLayout(this);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setPadding(20 * dp, 18 * dp, 20 * dp, 18 * dp);
        col.addView(txt("💡 HOW TO ACTUALLY GET A ROOM", "#00CC66", 13, true));
        col.addView(pad(txt(
                "• Online opens 90 days ahead — book at 10 AM sharp\n" +
                        "• No luck online? Go to CRO (Central Reception) near Tirumala bus stand, 24×7\n" +
                        "• Carry Aadhaar of ALL members + booking printout\n" +
                        "• Max stay in Tirumala = 24 hours\n" +
                        "• Weekdays & non-festival days = rooms easily available\n" +
                        "• Free lockers + bathing halls at PAC if no room needed",
                "#CCDDCC", 13, false), 10));
        card.addView(col);
        return card;
    }

    private CardView baseCard(String bg) {
        CardView card = new CardView(this);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.bottomMargin = 12 * dp;
        card.setLayoutParams(lp);
        card.setRadius(20 * dp);
        card.setCardElevation(10 * dp);
        card.setCardBackgroundColor(Color.parseColor(bg));
        return card;
    }

    private TextView txt(String s, String color, int size, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextColor(Color.parseColor(color)); t.setTextSize(size);
        if (bold) t.setTypeface(null, Typeface.BOLD);
        t.setLineSpacing(0, 1.35f);
        return t;
    }

    private TextView pad(TextView t, int top) { t.setPadding(0, top * dp, 0, 0); return t; }
}