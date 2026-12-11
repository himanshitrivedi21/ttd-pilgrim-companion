package com.example.ttdpilgrimcompanion;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class TransportActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try { if (getSupportActionBar() != null) getSupportActionBar().hide(); } catch (Exception ignored) {}
        setContentView(R.layout.activity_transport);

        Button btnBusMap = findViewById(R.id.btnBusMap);
        Button btnAlipiriMap = findViewById(R.id.btnAlipiriMap);
        Button btnSrivariMap = findViewById(R.id.btnSrivariMap);

        btnBusMap.setOnClickListener(v -> openMap("Tirumala Bus Stand APSRTC Tirupati"));
        btnAlipiriMap.setOnClickListener(v -> openMap("Alipiri Mettu Footpath Gate Tirupati"));
        btnSrivariMap.setOnClickListener(v -> openMap("Srivari Mettu Footpath Step Starting Point"));
    }

    private void openMap(String query) {
        Uri gmmIntentUri = Uri.parse("https://maps.google.com/maps?q=" + Uri.encode(query));
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps");
        try {
            startActivity(mapIntent);
        } catch (ActivityNotFoundException e) {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://maps.google.com/maps?q=" + Uri.encode(query))));
        }
    }
}