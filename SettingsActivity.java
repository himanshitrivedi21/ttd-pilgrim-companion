package com.example.ttdpilgrimcompanion;



import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try { if (getSupportActionBar() != null) getSupportActionBar().hide(); } catch (Exception ignored) {}
        setContentView(R.layout.activity_settings);

        SharedPreferences prefs = getSharedPreferences("TTD_PREFS", MODE_PRIVATE);
        String name  = prefs.getString("user_name", "Pilgrim");
        String phone = prefs.getString("user_phone", "");
        ((TextView) findViewById(R.id.tvUser)).setText("🙏 " + name + "  •  " + phone);
        ((TextView) findViewById(R.id.tvCurrentLang)).setText("Current: " + langName(prefs.getString("app_language", "en")));

        // 🌐 Change language → reuse picker, it saves & returns to Home
        findViewById(R.id.cardLang).setOnClickListener(v -> {
            Intent i = new Intent(this, LanguagePickerActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(i);
            finish();
        });

        findViewById(R.id.cardAbout).setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("🕉️ TTD Pilgrim Companion")
                .setMessage("Version 1.0\n\nLive queue data: tirumalainfo.com\nBackend API: ttd-apii.onrender.com\n\nBuilt with devotion by Krishnateja 🙏\nOm Namo Venkatesaya")
                .setPositiveButton("OK", null).show());

        findViewById(R.id.cardLogout).setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("Logout?")
                .setMessage("You'll need to verify OTP again.")
                .setPositiveButton("Logout", (d, w) -> {
                    prefs.edit().clear().apply();
                    Intent i = new Intent(this, LoginActivity.class);
                    i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(i);
                    finish();
                })
                .setNegativeButton("Cancel", null).show());
    }

    private String langName(String code) {
        switch (code) {
            case "hi": return "हिंदी"; case "te": return "తెలుగు"; case "ta": return "தமிழ்";
            case "kn": return "ಕನ್ನಡ"; case "ml": return "മലയാളം"; case "gu": return "ગુજરાતી";
            case "mr": return "मराठी"; case "bn": return "বাংলা"; case "pa": return "ਪੰਜਾਬੀ";
            default: return "English";
        }
    }
}