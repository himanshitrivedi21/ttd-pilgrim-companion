package com.example.ttdpilgrimcompanion;
// ⚠️ LINE 1 = YOUR package!

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class OtpActivity extends AppCompatActivity {

    private String correctOtp, name, phone;
    private CountDownTimer timer;
    private TextView tvTimer, tvResend;
    private EditText[] boxes;
    private boolean canResend = false;
    private boolean expired = false;
    private int wrongAttempts = 0;
    private static final int MAX_ATTEMPTS = 3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            if (getSupportActionBar() != null)
                getSupportActionBar().hide();
        } catch (Exception ignored) {}

        setContentView(R.layout.activity_otp);

        correctOtp = getIntent().getStringExtra("otp");
        name  = getIntent().getStringExtra("name");
        phone = getIntent().getStringExtra("phone"); // already has +91

        // Safety: if opened without data → back to login
        if (correctOtp == null || name == null || phone == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        ((TextView) findViewById(R.id.tvOtpPhone))
                .setText("OTP sent to " + phone);

        tvTimer  = findViewById(R.id.tvTimer);
        tvResend = findViewById(R.id.tvResend);

        boxes = new EditText[]{
                findViewById(R.id.otp1), findViewById(R.id.otp2),
                findViewById(R.id.otp3), findViewById(R.id.otp4),
                findViewById(R.id.otp5), findViewById(R.id.otp6)
        };

        // Auto-advance + auto-verify on last digit
        for (int i = 0; i < 6; i++) {
            final int idx = i;
            boxes[i].addTextChangedListener(new TextWatcher() {
                public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
                public void onTextChanged(CharSequence s, int a, int b, int c) {}
                public void afterTextChanged(Editable s) {
                    if (s.length() == 1 && idx < 5) boxes[idx + 1].requestFocus();
                    if (s.length() == 0 && idx > 0) boxes[idx - 1].requestFocus();
                    if (s.length() == 1 && idx == 5) verifyOtp(); // auto!
                }
            });
        }

        boxes[0].requestFocus();
        startTimer();

        findViewById(R.id.btnVerify).setOnClickListener(v -> verifyOtp());

        tvResend.setOnClickListener(v -> {
            if (canResend) {
                toast("🔄 Enter your number again to get new OTP");
                startActivity(new Intent(this, LoginActivity.class));
                finish();
            } else {
                toast("⏱️ Please wait for the timer!");
            }
        });
    }

    // ═══ VERIFY ═══
    private void verifyOtp() {
        if (expired) {
            toast("⏱️ OTP expired! Tap Resend");
            return;
        }

        StringBuilder entered = new StringBuilder();
        for (EditText b : boxes)
            entered.append(b.getText().toString().trim());

        if (entered.length() != 6) {
            toast("Enter all 6 digits!");
            return;
        }

        if (entered.toString().equals(correctOtp)) {
            if (timer != null) timer.cancel();
            saveAndProceed();
        } else {
            wrongAttempts++;
            clearBoxes();

            if (wrongAttempts >= MAX_ATTEMPTS) {
                toast("❌ 3 wrong attempts! Request new OTP");
                if (timer != null) timer.cancel();
                startActivity(new Intent(this, LoginActivity.class));
                finish();
            } else {
                toast("❌ Wrong OTP! " +
                        (MAX_ATTEMPTS - wrongAttempts) + " attempts left");
            }
        }
    }

    private void clearBoxes() {
        for (EditText b : boxes) b.setText("");
        boxes[0].requestFocus();
    }

    // ═══ TIMER ═══
    private void startTimer() {
        canResend = false;
        expired = false;
        tvResend.setTextColor(0xFF444466);
        tvResend.setText("Resend OTP");

        timer = new CountDownTimer(60000, 1000) {
            public void onTick(long ms) {
                tvTimer.setText("⏱️ " + (ms / 1000) + " seconds");
            }
            public void onFinish() {
                tvTimer.setText("⏱️ OTP Expired!");
                expired = true;
                canResend = true;
                tvResend.setTextColor(0xFFFF8C00);
                tvResend.setText("🔄 Resend OTP");
            }
        }.start();
    }

    // ═══ SUCCESS ═══
    private void saveAndProceed() {
        getSharedPreferences("TTD_PREFS", MODE_PRIVATE).edit()
                .putBoolean("logged_in", true)
                .putString("user_name", name)
                .putString("user_phone", phone)
                .apply();

        toast("✅ Verified! Swagatham, " + name + " 🙏");

        boolean langPicked = getSharedPreferences("TTD_PREFS", MODE_PRIVATE)
                .getBoolean("language_selected", false);

        Intent i = langPicked
                ? new Intent(this, MainActivity.class)
                : new Intent(this, LanguagePickerActivity.class);
        startActivity(i);
        finish();
    }

    private void toast(String m) {
        Toast.makeText(this, m, Toast.LENGTH_LONG).show();
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (timer != null) timer.cancel();
    }
}