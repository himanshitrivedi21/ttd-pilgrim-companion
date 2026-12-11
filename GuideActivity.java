package com.example.ttdpilgrimcompanion;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class GuideActivity extends AppCompatActivity {

    private TextToSpeech tts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            if (getSupportActionBar() != null) getSupportActionBar().hide();
        } catch (Exception ignored) {}
        setContentView(R.layout.activity_guide);

        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(Locale.ENGLISH);
                tts.setSpeechRate(0.95f);
            }
        });

        findViewById(R.id.guide1).setOnClickListener(v ->
                speak("Dress Code is Strict. Men must wear Dhoti or Pyjama with Shirt. Women must wear Saree or Salwar Kameez with Dupatta. No Sleeveless Clothes, Shorts, Jeans, T Shirts or Caps allowed inside Temple Premises.")
        );

        findViewById(R.id.guide2).setOnClickListener(v ->
                speak("Not Allowed Inside Temple. Mobile Phones, Cameras, Leather Items, Tobacco, Alcohol, Gutka and Non Vegetarian Food. All these items are Strictly Prohibited in Tirumala.")
        );

        findViewById(R.id.guide3).setOnClickListener(v ->
                speak("First Visit Sri Varahaswamy Temple before going for Lord Venkateswara Swamy Darshan. This is an Important Tradition followed by all Pilgrims.")
        );

        findViewById(R.id.guide4).setOnClickListener(v ->
                speak("Two Walking Routes to Tirumala. Alipiri Mettu has Three Thousand Five Hundred Fifty Steps and Nine Kilometers. Srivari Mettu has Two Thousand Four Hundred Steps and Two Point One Kilometers. Srivari Mettu is Easier Route.")
        );

        findViewById(R.id.guide5).setOnClickListener(v ->
                speak("Best Days to Visit Tirumala are Tuesday, Wednesday and Thursday. Avoid Weekends, Public Holidays and Festival Days to avoid Heavy Crowd.")
        );

        findViewById(R.id.guide6).setOnClickListener(v ->
                speak("Pro Tips for Pilgrims. Carry Valid ID Card, Water Bottle, Towel, Extra Socks and Comfortable Footwear. Chant Govinda Govinda Govinda while waiting in Queue. This gives lot of Positive Energy.")
        );
    }

    private void speak(String text) {
        if (tts != null) {
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null);
        }
    }

    @Override
    protected void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}