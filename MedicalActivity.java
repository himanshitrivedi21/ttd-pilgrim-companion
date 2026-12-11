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

public class MedicalActivity extends AppCompatActivity {

    // {emoji, name, where, timing, details, phone(or null), tag, tagColor}
    private static final String[][] HOSPITALS = {
            {"🏥", "Aswini Hospital (TTD)", "Near Tirumala bus stand", "24×7 • FREE",
                    "Emergency, general medicine, ICU, ambulance. Main hospital on the hill.", "08772263740", "MAIN", "#00CC66"},
            {"🩺", "SVIMS Super Speciality", "Tirupati, Alipiri road", "24×7",
                    "Heart, neuro, trauma. Serious cases are shifted here from Tirumala by ambulance.", "08772287777", "SERIOUS", "#FF4444"},
            {"🏨", "Ruia Govt Hospital", "Tirupati centre", "24×7 • FREE",
                    "Government general hospital, all departments.", "08772232401", "GOVT", "#FFD700"},
            {"💊", "TTD Pharmacy", "Near CRO, Tirumala", "24×7",
                    "Basic medicines, ORS, pain relief, glucose. Very cheap.", null, "MEDICINES", "#CC88FF"},
    };

    // {emoji, name, where}
    private static final String[][] FIRST_AID = {
            {"⛑️", "Vaikuntam Queue Complex", "Every few compartments — tell any volunteer in white"},
            {"⛑️", "Mahadwaram (Main gate)", "Right beside temple entrance"},
            {"⛑️", "Alipiri footpath", "Every 1 km on the steps, 24 hrs"},
            {"⛑️", "Srivari Mettu footpath", "Midway + top"},
            {"⛑️", "Bus stand & PAC", "Near lockers area"},
    };

    // {emoji, problem, what to do NOW}
    private static final String[][] QUICK = {
            {"🌡️", "Dizziness / heat stroke", "Sit in shade immediately • sip water slowly • wet cloth on neck • call volunteer. Free buttermilk & ORS in queue."},
            {"💧", "Dehydration", "Drink every 30 min in queue even if not thirsty • ORS from first aid • avoid tea/coffee only."},
            {"🦵", "Leg pain / cramps", "Stretch every hour • sit on compartment benches • pain spray at pharmacy • remove tight footwear."},
            {"🤢", "Vomiting / stomach", "Eat only TTD food • avoid street snacks • ORS + rest • pharmacy has tablets."},
            {"😮‍💨", "Breathlessness (hill air)", "Slow down on footpath • rest at each first-aid point • do not skip meals."},
            {"🩸", "Diabetic / BP patient", "Carry medicines + snack • tell volunteer your condition • request special queue if weak."},
    };

    // {emoji, who, benefit}
    private static final String[][] SPECIAL = {
            {"👴", "Senior citizens (65+)", "Separate FREE darshan at 10 AM & 3 PM • Supatham gate • carry age proof"},
            {"♿", "Physically challenged", "Same 10 AM / 3 PM entry • FREE wheelchairs at Supatham & bus stand"},
            {"👶", "Mothers with infant < 1 yr", "Special entry, no long queue • carry birth certificate"},
            {"🤰", "Pregnant women", "Request volunteer for priority • avoid Sarva darshan on crowd days"},
            {"👨‍⚕️", "Doctors (on duty)", "Special darshan with ID • report at Vigilance office"},
    };

    private int dp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try { if (getSupportActionBar() != null) getSupportActionBar().hide(); } catch (Exception ignored) {}
        setContentView(R.layout.activity_medical);
        dp = (int) getResources().getDisplayMetrics().density;

        findViewById(R.id.btn108).setOnClickListener(v -> dial("108"));
        findViewById(R.id.btnAswini).setOnClickListener(v -> dial("08772263740"));
        findViewById(R.id.btnNearest).setOnClickListener(v -> {
            try {
                Intent m = new Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=hospital+near+me"));
                startActivity(m);
            } catch (Exception e) {
                startActivity(new Intent(Intent.ACTION_VIEW,
                        Uri.parse("https://www.google.com/maps/search/hospital+near+me")));
            }
        });

        LinearLayout c = findViewById(R.id.medicalContainer);

        c.addView(header("🏥  HOSPITALS & PHARMACY"));
        for (String[] h : HOSPITALS) c.addView(hospitalCard(h));

        c.addView(header("⛑️  FIRST-AID POINTS"));
        CardView fa = baseCard("#0D0D2B");
        LinearLayout faCol = column();
        for (String[] f : FIRST_AID) {
            faCol.addView(txt(f[0] + "  " + f[1], "#FFFFFF", 15, true));
            faCol.addView(pad(txt("     " + f[2], "#9999BB", 12, false), 2, 10));
        }
        fa.addView(faCol); c.addView(fa);

        c.addView(header("⚡  QUICK HELP — WHAT TO DO NOW"));
        for (String[] q : QUICK) {
            CardView card = baseCard("#0A1A0A");
            LinearLayout col = column();
            col.addView(txt(q[0] + "  " + q[1], "#00CC88", 15, true));
            col.addView(pad(txt(q[2], "#CCDDCC", 13, false), 6, 0));
            card.addView(col); c.addView(card);
        }

        c.addView(header("🙏  SPECIAL CARE DARSHAN"));
        for (String[] s : SPECIAL) {
            CardView card = baseCard("#1A1400");
            LinearLayout col = column();
            col.addView(txt(s[0] + "  " + s[1], "#FFD700", 15, true));
            col.addView(pad(txt(s[2], "#DDCC99", 13, false), 6, 0));
            card.addView(col); c.addView(card);
        }

        // Carry list
        CardView tips = baseCard("#0D0D2B");
        LinearLayout tcol = column();
        tcol.addView(txt("🎒 CARRY IN YOUR BAG", "#FF8C00", 13, true));
        tcol.addView(pad(txt(
                "• Your regular medicines (3 days extra)\n" +
                        "• ORS sachets + glucose\n" +
                        "• Pain relief spray / balm\n" +
                        "• Small towel + water bottle (refill points everywhere)\n" +
                        "• Prescription copy for BP/diabetes\n" +
                        "• Emergency contact written on paper (phones go in locker!)",
                "#BBBBDD", 13, false), 10, 0));
        tips.addView(tcol); c.addView(tips);
    }

    private void dial(String n) {
        startActivity(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + n)));
    }

    private CardView hospitalCard(String[] h) {
        CardView card = baseCard("#0D0D2B");
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setPadding(18 * dp, 18 * dp, 18 * dp, 18 * dp);

        TextView emoji = new TextView(this);
        emoji.setText(h[0]); emoji.setTextSize(34); emoji.setPadding(0, 0, 16 * dp, 0);
        row.addView(emoji);

        LinearLayout col = new LinearLayout(this);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1f));

        LinearLayout top = new LinearLayout(this);
        TextView name = txt(h[1], "#FFFFFF", 16, true);
        name.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1f));
        top.addView(name);
        TextView tag = txt(h[6], "#050510", 9, true);
        tag.setBackgroundColor(Color.parseColor(h[7]));
        tag.setPadding(8 * dp, 2 * dp, 8 * dp, 2 * dp);
        top.addView(tag);
        col.addView(top);

        col.addView(pad(txt("📍 " + h[2], "#888899", 12, false), 4, 0));
        col.addView(pad(txt("⏰ " + h[3], "#00CC88", 13, true), 4, 0));
        col.addView(pad(txt(h[4], "#BBBBDD", 12, false), 6, 0));

        if (h[5] != null) {
            Button b = new Button(this);
            b.setText("📞  CALL");
            b.setTextColor(Color.WHITE); b.setTypeface(null, Typeface.BOLD); b.setAllCaps(false);
            b.setBackgroundColor(Color.parseColor("#FF8C00"));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-2, -2);
            lp.topMargin = 10 * dp; b.setLayoutParams(lp);
            b.setOnClickListener(v -> dial(h[5]));
            col.addView(b);
        }
        row.addView(col);
        card.addView(row);
        return card;
    }

    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(20 * dp, 18 * dp, 20 * dp, 18 * dp);
        return l;
    }

    private TextView header(String s) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextColor(Color.parseColor("#FFD700")); t.setTextSize(14);
        t.setTypeface(null, Typeface.BOLD); t.setLetterSpacing(0.1f);
        t.setPadding(6 * dp, 14 * dp, 6 * dp, 12 * dp);
        return t;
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

    private TextView pad(TextView t, int top, int bottom) {
        t.setPadding(0, top * dp, 0, bottom * dp); return t;
    }
}