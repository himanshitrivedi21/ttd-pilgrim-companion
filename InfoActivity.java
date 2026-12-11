package com.example.ttdpilgrimcompanion;


import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class InfoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try { if (getSupportActionBar() != null) getSupportActionBar().hide(); } catch (Exception ignored) {}
        setContentView(R.layout.activity_info);

        Intent in = getIntent();
        ((TextView) findViewById(R.id.tvIcon)).setText(in.getStringExtra("icon"));
        ((TextView) findViewById(R.id.tvTitle)).setText(in.getStringExtra("title"));
        ((TextView) findViewById(R.id.tvSubtitle)).setText(in.getStringExtra("subtitle"));
        ((TextView) findViewById(R.id.tvContent)).setText(in.getStringExtra("content"));

        setupCall(R.id.cardCall, R.id.btnCall, in.getStringExtra("call1"), in.getStringExtra("call1Label"));
        setupCall(R.id.cardCall2, R.id.btnCall2, in.getStringExtra("call2"), in.getStringExtra("call2Label"));
    }

    private void setupCall(int cardId, int btnId, String number, String label) {
        if (number == null) return;
        View card = findViewById(cardId);
        Button btn = findViewById(btnId);
        card.setVisibility(View.VISIBLE);
        if (label != null) btn.setText(label);
        btn.setOnClickListener(v ->
                startActivity(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + number))));
    }
}