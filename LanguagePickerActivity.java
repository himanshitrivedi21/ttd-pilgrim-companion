package com.example.ttdpilgrimcompanion;
// ⚠️ LINE 1 = YOUR package!

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LanguagePickerActivity extends AppCompatActivity {

    private final String[] LANG_NAMES = {
            "English", "हिंदी (Hindi)", "తెలుగు (Telugu)",
            "தமிழ் (Tamil)", "ಕನ್ನಡ (Kannada)", "മലയാളം (Malayalam)",
            "ગુજરાતી (Gujarati)", "मराठी (Marathi)",
            "বাংলা (Bengali)", "ਪੰਜਾਬੀ (Punjabi)"
    };
    private final String[] LANG_CODES = {
            "en", "hi", "te", "ta", "kn", "ml", "gu", "mr", "bn", "pa"
    };

    private int selected = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try { if (getSupportActionBar() != null) getSupportActionBar().hide(); } catch (Exception ignored) {}
        setContentView(R.layout.activity_language);

        ListView lv = findViewById(R.id.lvLanguages);
        Button btnContinue = findViewById(R.id.btnContinue);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_single_choice, LANG_NAMES);
        lv.setAdapter(adapter);
        lv.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
        lv.setItemChecked(0, true);

        lv.setOnItemClickListener((p, v, pos, id) -> selected = pos);

        btnContinue.setOnClickListener(v -> {
            SharedPreferences prefs = getSharedPreferences("TTD_PREFS", MODE_PRIVATE);
            prefs.edit()
                    .putBoolean("language_selected", true)
                    .putString("app_language", LANG_CODES[selected])
                    .apply();

            Toast.makeText(this, "✅ " + LANG_NAMES[selected], Toast.LENGTH_SHORT).show();

            startActivity(new Intent(this, HomeActivity.class));   // 🏠 HOME
            finish();
        });
    }
}