package com.example.ttdpilgrimcompanion;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class FoodActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try { if (getSupportActionBar() != null) getSupportActionBar().hide(); } catch (Exception ignored) {}
        setContentView(R.layout.activity_food);

        Button btnMap = findViewById(R.id.btnAnnadanamMap);
        btnMap.setOnClickListener(v -> {
            String query = "Sri Venkateswara Nitya Annaprasadam Complex Tirumala";
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://maps.google.com/maps?q=" + Uri.encode(query)));
            mapIntent.setPackage("com.google.android.apps.maps");
            try {
                startActivity(mapIntent);
            } catch (ActivityNotFoundException e) {
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://maps.google.com/maps?q=" + Uri.encode(query))));
            }
        });
    }
}