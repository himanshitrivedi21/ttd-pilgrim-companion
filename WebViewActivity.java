package com.example.ttdpilgrimcompanion;
// ⚠️ LINE 1 = YOUR package!

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class WebViewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_webview);

        String url   = getIntent().getStringExtra("url");
        String title = getIntent().getStringExtra("title");

        TextView tvTitle = findViewById(R.id.tvWebTitle);
        tvTitle.setText(title != null ? title : "TTD");

        WebView webView = findViewById(R.id.webView);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setMediaPlaybackRequiresUserGesture(false);

        // ========================================================
        // SMART LINK HANDLER — the magic!
        // Maps links  → REAL Google Maps app (3D + navigation!)
        // tel: links  → phone dialer
        // everything else → stays inside the app
        // ========================================================
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {

                if (url.contains("maps.google") || url.contains("google.com/maps")
                        || url.startsWith("geo:")) {
                    // Open REAL Google Maps app! 🧭
                    try {
                        Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                        i.setPackage("com.google.android.apps.maps");
                        startActivity(i);
                    } catch (Exception e) {
                        // Maps app not installed → open in browser
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
                    }
                    return true; // we handled it
                }

                if (url.startsWith("tel:")) {
                    // Open phone dialer! 📞
                    startActivity(new Intent(Intent.ACTION_DIAL, Uri.parse(url)));
                    return true;
                }

                if (url.contains("ttdsevaonline") || url.contains("translate.google")) {
                    // External sites → open in real browser (they block WebViews too)
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
                    return true;
                }

                return false; // load inside WebView normally
            }
        });

        webView.loadUrl(url);
    }
}