package com.example.ttdpilgrimcompanion;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.tts.TextToSpeech;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Locale;

public class TalkActivity extends AppCompatActivity {

    private TextToSpeech tts;
    private boolean ttsReady = false;
    private EditText etTranslate;
    private TextView tvTranslatedResult;
    private Button btnTranslate, btnSpeakTranslated;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            if (getSupportActionBar() != null) {
                getSupportActionBar().hide();
            }
        } catch (Exception ignored) {}

        setContentView(R.layout.activity_talk);

        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                int result = tts.setLanguage(new Locale("te", "IN")); // Set voice to Telugu
                ttsReady = (result != TextToSpeech.LANG_MISSING_DATA && result != TextToSpeech.LANG_NOT_SUPPORTED);
            }
        });

        etTranslate = findViewById(R.id.etTranslate);
        tvTranslatedResult = findViewById(R.id.tvTranslatedResult);
        btnTranslate = findViewById(R.id.btnTranslate);
        btnSpeakTranslated = findViewById(R.id.btnSpeakTranslated);

        // Quick preset phrase cards (Tap to speak instantly)
        setupPhrase(R.id.phrase1, "Hello. Namaskaram. నమస్కారం.");
        setupPhrase(R.id.phrase2, "Thank You. Dhanyavadalu. ధన్యవాదాలు.");
        setupPhrase(R.id.phrase3, "I need help. Sahayam Kavali. సహాయం కావాలి.");
        setupPhrase(R.id.phrase4, "Where is Darshan. Darshanam Ekkada. దర్శనం ఎక్కడ.");
        setupPhrase(R.id.phrase5, "I need Water. Neellu Kavali. నీళ్లు కావాలి.");
        setupPhrase(R.id.phrase6, "I need Doctor. Doctor Kavali. డాక్టర్ కావాలి.");
        setupPhrase(R.id.phrase7, "Where is Room. Room Ekkada. రూమ్ ఎక్కడ.");
        setupPhrase(R.id.phrase8, "Where is Bathroom. Bathroom Ekkada. బాత్రూమ్ ఎక్కడ.");
        setupPhrase(R.id.phrase9, "I am Hungry. Naku Aakali Vestundi. నాకు ఆకలి వేస్తోంది.");
        setupPhrase(R.id.phrase10, "Govinda Govinda Govinda");

        // 🌐 LIVE REAL-TIME TRANSLATOR (Like Google Translate)
        btnTranslate.setOnClickListener(v -> {
            String text = etTranslate.getText().toString().trim();
            if (text.isEmpty()) {
                Toast.makeText(TalkActivity.this, "Type something to translate", Toast.LENGTH_SHORT).show();
                return;
            }

            tvTranslatedResult.setText("⏳ Translating like Google...");

            // Run network request in background thread (required for API calls)
            new Thread(() -> {
                try {
                    String encoded = URLEncoder.encode(text, "UTF-8");

                    // Fetch live translations from free translation engine
                    String te = fetchApiTranslation(encoded, "en", "te"); // Telugu
                    String hi = fetchApiTranslation(encoded, "en", "hi"); // Hindi
                    String ta = fetchApiTranslation(encoded, "en", "ta"); // Tamil

                    // Update UI on main thread
                    new Handler(Looper.getMainLooper()).post(() -> {
                        String result = "🇬🇧 English: " + text + "\n\n" +
                                "🟡 Telugu: " + te + "\n" +
                                "🟠 Hindi: " + hi + "\n" +
                                "🔴 Tamil: " + ta;
                        tvTranslatedResult.setText(result);
                        speakVoice(te); // Speak the Telugu translation aloud
                    });

                } catch (Exception e) {
                    new Handler(Looper.getMainLooper()).post(() ->
                            tvTranslatedResult.setText("❌ Translation failed. Check internet connection.")
                    );
                }
            }).start();
        });

        btnSpeakTranslated.setOnClickListener(v -> {
            String text = etTranslate.getText().toString().trim();
            if (!text.isEmpty()) {
                speakVoice(text);
            } else {
                Toast.makeText(TalkActivity.this, "Type something first", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupPhrase(int cardId, String phrase) {
        CardView card = findViewById(cardId);
        if (card != null) {
            card.setOnClickListener(v -> speakVoice(phrase));
        }
    }

    // Helper method to query free live translation server
    private String fetchApiTranslation(String query, String fromLang, String toLang) {
        try {
            String urlStr = "https://api.mymemory.translated.net/get?q=" + query + "&langpair=" + fromLang + "|" + toLang;
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
            reader.close();

            JSONObject json = new JSONObject(sb.toString());
            return json.getJSONObject("responseData").getString("translatedText");
        } catch (Exception e) {
            return "Translation unavailable";
        }
    }

    private void speakVoice(String text) {
        if (tts != null && ttsReady) {
            if (tts.isSpeaking()) {
                tts.stop();
            }
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null);
        } else {
            Toast.makeText(this, "🔊 Voice engine loading...", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
            tts = null;
        }
        super.onDestroy();
    }
}