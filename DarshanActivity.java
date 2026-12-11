package com.example.ttdpilgrimcompanion;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class DarshanActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try { if (getSupportActionBar() != null) getSupportActionBar().hide(); } catch (Exception ignored) {}
        setContentView(R.layout.activity_darshan);
    }
}