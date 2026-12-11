package com.example.ttdpilgrimcompanion;


import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.animation.CycleInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class LoginActivity extends AppCompatActivity {

    private EditText etName, etPhone;
    private Button btnGetOtp;
    private TextView tvNameStatus, tvPhoneStatus;

    private static final List<String> BLOCKED_NAMES = Arrays.asList(
            "test", "asdf", "qwerty", "abcd", "xxxx", "aaaa", "bbbb",
            "dummy", "fake", "user", "admin", "hello", "name", "abc",
            "xyz", "aaa", "bbb", "ccc", "ddd", "eee", "demo", "sample");

    private static final List<String> FAKE_NUMBERS = Arrays.asList(
            "9876543210", "1234567890", "9999999999", "8888888888",
            "7777777777", "6666666666", "9000000000", "8000000000",
            "7000000000", "6000000000");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try { if (getSupportActionBar() != null) getSupportActionBar().hide(); } catch (Exception ignored) {}

        boolean loggedIn = getSharedPreferences("TTD_PREFS", MODE_PRIVATE).getBoolean("logged_in", false);
        if (loggedIn) {
            startActivity(new Intent(this, HomeActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_login);

        etName        = findViewById(R.id.etName);
        etPhone       = findViewById(R.id.etPhone);
        btnGetOtp     = findViewById(R.id.btnGetOtp);
        tvNameStatus  = findViewById(R.id.tvNameStatus);
        tvPhoneStatus = findViewById(R.id.tvPhoneStatus);

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override public void handleOnBackPressed() { finishAffinity(); }
        });

        etName.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            public void onTextChanged(CharSequence s, int a, int b, int c) {}
            public void afterTextChanged(Editable s) {
                showStatus(tvNameStatus, s.toString(), getNameError(s.toString()), "Valid name");
            }
        });

        etPhone.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            public void onTextChanged(CharSequence s, int a, int b, int c) {}
            public void afterTextChanged(Editable s) {
                showStatus(tvPhoneStatus, s.toString(), getPhoneError(s.toString()), "Valid number");
            }
        });

        btnGetOtp.setOnClickListener(v -> {
            String name  = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();

            String nameError = getNameError(name);
            if (nameError != null) {
                etName.setError(nameError); etName.requestFocus(); shake(etName); return;
            }
            String phoneError = getPhoneError(phone);
            if (phoneError != null) {
                etPhone.setError(phoneError); etPhone.requestFocus(); shake(etPhone); return;
            }
            generateAndSendOtp(name, phone);
        });
    }

    private void showStatus(TextView tv, String input, String error, String okMsg) {
        if (tv == null) return;
        if (input.isEmpty()) { tv.setText(""); return; }
        if (error == null) { tv.setText("✅ " + okMsg); tv.setTextColor(0xFF00CC66); }
        else               { tv.setText("❌ " + error); tv.setTextColor(0xFFFF4444); }
    }

    private String getNameError(String name) {
        String t = name == null ? "" : name.trim();
        if (t.isEmpty())                return "Name cannot be empty";
        if (t.length() < 3)             return "Name too short (min 3 letters)";
        if (t.length() > 30)            return "Name too long (max 30 letters)";
        if (!t.matches("[a-zA-Z ]+"))   return "Only letters allowed";
        if (t.contains("  "))           return "Remove extra spaces";
        String letters = t.toLowerCase().replace(" ", "");
        if (letters.length() < 3)                    return "Enter your real name";
        if (letters.chars().distinct().count() < 2)  return "Enter your real name";
        if (BLOCKED_NAMES.contains(letters))         return "Enter your REAL name";
        if (letters.matches(".*(.)\\1{3,}.*"))       return "Enter your real name";
        if (!letters.matches(".*[aeiou].*"))         return "Enter your real name";
        return null;
    }

    private String getPhoneError(String phone) {
        String p = phone == null ? "" : phone.trim();
        if (p.isEmpty())              return "Mobile number required";
        if (!p.matches("[0-9]+"))     return "Only numbers allowed";
        if (p.length() != 10)         return "Must be exactly 10 digits";
        if (p.charAt(0) < '6')        return "Must start with 6, 7, 8 or 9";
        if (p.matches("(\\d)\\1{9}")) return "Enter your real mobile number";
        boolean asc = true, desc = true;
        for (int i = 1; i < 10; i++) {
            if (p.charAt(i) != p.charAt(i - 1) + 1) asc = false;
            if (p.charAt(i) != p.charAt(i - 1) - 1) desc = false;
        }
        if (asc || desc)                          return "Enter your real mobile number";
        if (FAKE_NUMBERS.contains(p))             return "Enter your real mobile number";
        if (p.chars().distinct().count() < 3)     return "Enter your real mobile number";
        return null;
    }

    private void generateAndSendOtp(String name, String phone) {
        String otp = String.format("%06d", new Random().nextInt(900000) + 100000);
        btnGetOtp.setEnabled(false);
        btnGetOtp.setText("✅ OTP Sent!");
        Toast.makeText(this, "📲 OTP sent to +91" + phone + "\nYour OTP: " + otp, Toast.LENGTH_LONG).show();

        Intent i = new Intent(this, OtpActivity.class);
        i.putExtra("otp", otp);
        i.putExtra("name", name);
        i.putExtra("phone", "+91" + phone);
        startActivity(i);

        btnGetOtp.postDelayed(() -> {
            btnGetOtp.setEnabled(true);
            btnGetOtp.setText("📲 GET OTP");
        }, 3000);
    }

    // SAFE shake — no resource loading, cannot crash
    private void shake(View v) {
        TranslateAnimation anim = new TranslateAnimation(0, 12, 0, 0);
        anim.setDuration(400);
        anim.setInterpolator(new CycleInterpolator(4));
        v.startAnimation(anim);
    }
}