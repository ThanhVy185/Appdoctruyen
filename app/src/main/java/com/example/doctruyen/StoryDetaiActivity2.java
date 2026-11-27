package com.example.doctruyen;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class StoryDetaiActivity2 extends AppCompatActivity {

    private ImageView imgStory, imageView;
    private TextView txtTitle, txtContent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_story_detai2);

        imgStory = findViewById(R.id.imgStory);
        txtTitle = findViewById(R.id.txtTitle);
        txtContent = findViewById(R.id.txtContent);
        imageView = findViewById(R.id.imgStory);
        // Nhận dữ liệu từ Intent
        Intent intent = getIntent();
        int imageResId = getIntent().getIntExtra("imageResId", 0);
        String title = intent.getStringExtra("title");
        String content = intent.getStringExtra("content");

        // Gán dữ liệu lên giao diện
        imageView.setImageResource(imageResId); // ✅ Hiển thị ảnh đúng cách
        txtTitle.setText(title);
        txtContent.setText(content); // Hiển thị nội dung truyện





    }




}
