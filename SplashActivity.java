package com.example.ttdpilgrimcompanion;

import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private boolean moved = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try { if (getSupportActionBar() != null) getSupportActionBar().hide(); } catch (Exception ignored) {}
        setContentView(R.layout.activity_splash);

        startAnimations();
        playChant();

        findViewById(R.id.tapLayer).setOnClickListener(v -> goNext());
        new Handler(Looper.getMainLooper()).postDelayed(this::goNext, 4000);
    }

    // Swamy image: fade in + gentle zoom
    private void startAnimations() {
        View swamy = findViewById(R.id.ivSwamy);

        Animation fade = new AlphaAnimation(0.0f, 1.0f);
        fade.setDuration(2000);

        Animation zoom = new ScaleAnimation(
                0.8f, 1.0f, 0.8f, 1.0f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        zoom.setDuration(2000);

        AnimationSet set = new AnimationSet(true);
        set.addAnimation(fade);
        set.addAnimation(zoom);
        swamy.startAnimation(set);
    }

    // Chant (crash-proof)
    private void playChant() {
        try {
            mediaPlayer = MediaPlayer.create(this, R.raw.chant);
            if (mediaPlayer != null) mediaPlayer.start();
        } catch (Exception ignored) {}
    }

    // Navigation
    private void goNext() {
        if (moved) return;
        moved = true;
        stopAudio();
        try {
            SharedPreferences prefs = getSharedPreferences("TTD_PREFS", MODE_PRIVATE);
            boolean loggedIn   = prefs.getBoolean("logged_in", false);
            boolean langPicked = prefs.getBoolean("language_selected", false);

            Intent intent;
            if (!loggedIn) {
                intent = new Intent(this, LoginActivity.class);          // 1st: LOGIN
            } else if (!langPicked) {
                intent = new Intent(this, LanguagePickerActivity.class); // 2nd: LANGUAGE
            } else {
                intent = new Intent(this, HomeActivity.class);           // returning: HOME 🏠
            }
            startActivity(intent);
            finish();
        } catch (Exception e) {
            startActivity(new Intent(this, HomeActivity.class));
            finish();
        }
    }

    private void stopAudio() {
        try {
            if (mediaPlayer != null) {
                if (mediaPlayer.isPlaying()) mediaPlayer.stop();
                mediaPlayer.release();
                mediaPlayer = null;
            }
        } catch (Exception ignored) {}
    }

    @Override
    protected void onDestroy() {
        stopAudio();
        super.onDestroy();
    }
}