package com.example.ttdpilgrimcompanion;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import java.util.ArrayList;
import java.util.List;

public class PlacesActivity extends AppCompatActivity {

    // {name, emoji, distance, WHY VISIT, BEST TIME, imgPrefix, lat, lng, mapsQuery}
    private static final String[][] TIRUMALA = {
            {"Silathoranam", "🪨", "1 km from temple",
                    "One of only 3 natural rock arches on Earth, 1.5 billion years old. Legend says the Lord's idol is exactly this shape — geologists say it proves the hills are older than the Himalayas. Standing under it feels like standing under time itself.",
                    "6–9 AM (cool, empty, golden light)", "silathoranam", "13.6924", "79.3559", "Silathoranam Tirumala"},
            {"Srivari Padalu", "👣", "1.5 km",
                    "The Lord's FIRST footprints when He descended to earth. Highest point of the seven hills — you see all of Tirumala below. Devotees say wishes made here reach Him fastest.",
                    "Sunrise or sunset", "srivaripadalu", "13.6949", "79.3607", "Srivari Padalu Tirumala"},
            {"Akasaganga Teertham", "💧", "3 km",
                    "The waterfall whose water bathes the Lord every single morning in abhishekam. Sage Anjana did penance here and was blessed with Hanuman. Touching this water = touching what touches Him.",
                    "Morning, before 10 AM", "akasaganga", "13.6967", "79.3287", "Akasa Ganga Tirumala"},
            {"Papavinasam", "🌊", "5 km",
                    "Name means 'destroyer of sins'. Seven streams fall from the dam — a dip under them is said to wash away lifetimes of karma. Most powerful teertham on the hill.",
                    "Early morning, carry dry clothes", "papavinasam", "13.7167", "79.3264", "Papavinasam Tirumala"},
            {"Varahaswamy Temple", "🐗", "Beside main temple",
                    "Tirumala originally belonged to Lord Varaha. Venkateswara asked Him for land — the deal was: Varaha gets first darshan and first naivedyam forever. Skip this = your darshan is incomplete by tradition.",
                    "Right BEFORE joining main queue", "varahaswamy", "13.6833", "79.3474", "Varahaswamy Temple Tirumala"},
            {"Japali Teertham", "🌳", "7 km",
                    "Hanuman temple hidden in deep forest, where Anjana Devi prayed for a son. Total silence, ancient trees, a pond that never dries. The most peaceful spot on the hill.",
                    "Morning, go by TTD bus", "japali", "13.6744", "79.3280", "Japali Teertham Tirumala"},
            {"Sri Vari Museum", "🏛️", "0.5 km",
                    "1000 years of temple history in one place — royal jewels, ancient inscriptions, how Laddu is made, old queue systems. Understand WHAT you're about to see before darshan.",
                    "Afternoon (AC, escape the heat)", "museum", "13.6815", "79.3520", "Sri Venkateswara Museum Tirumala"},
            {"Chakra Teertham", "🐚", "3 km",
                    "Vishnu's Sudarshana Chakra is carved into living rock here by nature itself. Cave shrine, waterfall in monsoon, almost no crowd. Ideal for meditation.",
                    "Monsoon for waterfall, else morning", "chakra", "13.6905", "79.3395", "Chakra Teertham Tirumala"},
    };

    private static final String[][] TIRUPATI = {
            {"Padmavathi Temple", "🪷", "Tiruchanur, 5 km",
                    "Goddess Padmavathi is the Lord's consort. Firm belief: darshan of Venkateswara is INCOMPLETE without visiting Her after. She grants what He blesses. Most pilgrims come here right after descending.",
                    "After Tirumala darshan, evening", "padmavathi", "13.6018", "79.4316", "Padmavathi Temple Tiruchanur"},
            {"Kapila Teertham", "🐂", "Foot of hill, 3 km",
                    "Only Shiva temple under TTD. Sage Kapila prayed here; a waterfall pours straight into the temple tank from the hills. Bathe here before climbing — tradition for footpath pilgrims.",
                    "Morning, or Karthika month", "kapila", "13.6486", "79.4150", "Kapila Theertham Tirupati"},
            {"Govindaraja Swamy Temple", "🛕", "Near railway station",
                    "Lord Venkateswara's elder BROTHER. Legend: He lent the Lord money for His wedding and still counts it — the reclining idol is shown 'measuring wealth'. 900-year-old Chola architecture.",
                    "Evening aarti", "govindaraja", "13.6320", "79.4197", "Govindaraja Swamy Temple Tirupati"},
            {"ISKCON Tirupati", "🎶", "Near Alipiri, 2 km",
                    "Radha-Govinda temple with non-stop kirtan, spotless marble, and free prasadam. If Tirumala queue exhausted you, this is where devotion feels light and joyful again.",
                    "Evening 6–8 PM aarti", "iskcon", "13.6390", "79.4055", "ISKCON Tirupati"},
            {"Sri Kalyana Venkateswara", "💍", "Srinivasa Mangapuram, 12 km",
                    "The Lord stayed here for 6 months after marrying Padmavathi. Newlyweds and couples seeking marriage pray here — it's called the 'wedding temple'. Also start of Srivari Mettu footpath.",
                    "Morning", "kalyanavenkat", "13.5945", "79.3352", "Kalyana Venkateswara Temple Srinivasa Mangapuram"},
            {"Chandragiri Fort", "🏰", "12 km",
                    "Vijayanagara kings ruled from here; the Raja Mahal was where the deed for Madras (Chennai) was signed to the British in 1639. Sound & light show tells Tirumala's royal history.",
                    "Evening for light show", "chandragiri", "13.5833", "79.3167", "Chandragiri Fort"},
            {"Talakona Waterfalls", "🏞️", "50 km",
                    "Tallest waterfall in Andhra Pradesh (270 ft) inside a tiger reserve. Sacred Siddheswara temple at base. A full-day escape into pure forest after the temple crowd.",
                    "Monsoon / winter, full day trip", "talakona", "13.8067", "79.2133", "Talakona Waterfalls"},
            {"Srinivasa Mangapuram", "🌾", "12 km",
                    "Ancient village temple town, base of the Srivari Mettu footpath (2400 steps, shortest climb). Quieter than Alipiri, surrounded by fields.",
                    "Start climb 5–6 AM", "srinivasamangapuram", "13.5945", "79.3352", "Srinivasa Mangapuram"},
    };

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final List<Runnable> slideshows = new ArrayList<>();
    private int dp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try { if (getSupportActionBar() != null) getSupportActionBar().hide(); } catch (Exception ignored) {}
        setContentView(R.layout.activity_places);
        dp = (int) getResources().getDisplayMetrics().density;

        LinearLayout c = findViewById(R.id.placesContainer);
        c.addView(sectionHeader("⛰️  TIRUMALA  •  On the Hill"));
        for (String[] p : TIRUMALA) c.addView(buildCard(p));
        c.addView(sectionHeader("🏙️  TIRUPATI  •  Down the Hill"));
        for (String[] p : TIRUPATI) c.addView(buildCard(p));
    }

    private View sectionHeader(String text) {
        TextView t = new TextView(this);
        t.setText(text);
        t.setTextColor(Color.parseColor("#FFD700"));
        t.setTextSize(15);
        t.setTypeface(null, Typeface.BOLD);
        t.setLetterSpacing(0.1f);
        t.setPadding(6 * dp, 14 * dp, 6 * dp, 14 * dp);
        return t;
    }

    private View buildCard(String[] p) {
        CardView card = new CardView(this);
        LinearLayout.LayoutParams clp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        clp.bottomMargin = 16 * dp;
        card.setLayoutParams(clp);
        card.setRadius(24 * dp);
        card.setCardElevation(14 * dp);
        card.setCardBackgroundColor(Color.parseColor("#0D0D2B"));

        LinearLayout col = new LinearLayout(this);
        col.setOrientation(LinearLayout.VERTICAL);

        // PHOTO AREA
        FrameLayout photoBox = new FrameLayout(this);
        photoBox.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 210 * dp));
        photoBox.setBackgroundColor(Color.parseColor("#080820"));

        TextView placeholder = new TextView(this);
        placeholder.setText(p[1]); placeholder.setTextSize(64); placeholder.setGravity(Gravity.CENTER);
        placeholder.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        photoBox.addView(placeholder);

        ImageView imgA = new ImageView(this), imgB = new ImageView(this);
        for (ImageView iv : new ImageView[]{imgA, imgB}) {
            iv.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
            photoBox.addView(iv);
        }

        photoBox.addView(chip("● LIVE VIEW", "#FFFFFF", "#CC8B0000", Gravity.START));
        photoBox.addView(chip("📍 " + p[2], "#FFD700", "#CC0D0D2B", Gravity.END));
        col.addView(photoBox);
        startSlideshow(imgA, imgB, p[5]);

        // TEXT
        LinearLayout body = new LinearLayout(this);
        body.setOrientation(LinearLayout.VERTICAL);
        body.setPadding(20 * dp, 16 * dp, 20 * dp, 20 * dp);

        body.addView(text(p[1] + "  " + p[0], "#FFD700", 19, true, 0, 10));
        body.addView(text("✨ WHY VISIT", "#B8860B", 11, true, 0, 4));
        body.addView(text(p[3], "#CCCCEE", 14, false, 0, 12));
        body.addView(text("⏰ BEST TIME:  " + p[4], "#00CC88", 13, true, 0, 16));

        Button btn = new Button(this);
        btn.setText("🔄  360° LIVE VIEW");
        btn.setTextColor(Color.WHITE);
        btn.setTypeface(null, Typeface.BOLD);
        btn.setAllCaps(false);
        btn.setBackgroundColor(Color.parseColor("#FF8C00"));
        btn.setOnClickListener(v -> open360(p[6], p[7], p[8]));
        body.addView(btn);

        col.addView(body);
        card.addView(col);
        return card;
    }

    private TextView text(String s, String color, int size, boolean bold, int top, int bottom) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextColor(Color.parseColor(color)); t.setTextSize(size);
        if (bold) t.setTypeface(null, Typeface.BOLD);
        t.setLineSpacing(0, 1.4f);
        t.setPadding(0, top * dp, 0, bottom * dp);
        return t;
    }

    private TextView chip(String s, String fg, String bg, int gravity) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextColor(Color.parseColor(fg)); t.setTextSize(10);
        t.setBackgroundColor(Color.parseColor(bg));
        t.setPadding(10 * dp, 4 * dp, 10 * dp, 4 * dp);
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(-2, -2, gravity);
        lp.setMargins(12 * dp, 12 * dp, 12 * dp, 0);
        t.setLayoutParams(lp);
        return t;
    }

    private void startSlideshow(ImageView a, ImageView b, String prefix) {
        List<Integer> ids = new ArrayList<>();
        for (int i = 1; i <= 3; i++) {
            int id = getResources().getIdentifier(prefix + "_" + i, "drawable", getPackageName());
            if (id != 0) ids.add(id);
        }
        if (ids.isEmpty()) { a.setVisibility(View.GONE); b.setVisibility(View.GONE); return; }
        a.setImageResource(ids.get(0)); b.setAlpha(0f);
        if (ids.size() == 1) return;

        final int[] idx = {0}; final boolean[] showingA = {true};
        Runnable r = new Runnable() {
            @Override public void run() {
                idx[0] = (idx[0] + 1) % ids.size();
                ImageView front = showingA[0] ? a : b, back = showingA[0] ? b : a;
                back.setImageResource(ids.get(idx[0]));
                AlphaAnimation in = new AlphaAnimation(0f, 1f); in.setDuration(900); in.setFillAfter(true);
                AlphaAnimation out = new AlphaAnimation(1f, 0f); out.setDuration(900); out.setFillAfter(true);
                back.setAlpha(1f); back.startAnimation(in); front.startAnimation(out);
                showingA[0] = !showingA[0];
                handler.postDelayed(this, 2500);
            }
        };
        slideshows.add(r);
        handler.postDelayed(r, 2500);
    }

    private void open360(String lat, String lng, String query) {
        try {
            Intent sv = new Intent(Intent.ACTION_VIEW, Uri.parse("google.streetview:cbll=" + lat + "," + lng));
            sv.setPackage("com.google.android.apps.maps");
            startActivity(sv);
        } catch (Exception e1) {
            try {
                startActivity(new Intent(Intent.ACTION_VIEW,
                        Uri.parse("geo:" + lat + "," + lng + "?q=" + Uri.encode(query) + "&z=18")));
            } catch (Exception e2) {
                startActivity(new Intent(Intent.ACTION_VIEW,
                        Uri.parse("https://www.google.com/maps/search/?api=1&query=" + Uri.encode(query))));
            }
        }
    }

    @Override
    protected void onDestroy() {
        for (Runnable r : slideshows) handler.removeCallbacks(r);
        super.onDestroy();
    }
}