package com.example.doctruyen;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Tạo độ trễ (thời gian hiển thị Splash)
        int SPLASH_DISPLAY_LENGTH = 2000; // 3 giây

        new Handler().postDelayed(() -> {
            // Chuyển sang màn hình Login sau khi Splash kết thúc
            Intent intent = new Intent(SplashActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        }, SPLASH_DISPLAY_LENGTH);
    }
}
