package com.example.doctruyen;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdminActivity extends AppCompatActivity {
    Button  btnAddStory,btnDelStory,btnUpDateStory, btnLogoutadmin;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);


         btnAddStory = findViewById(R.id.btn_add_story);
        btnAddStory.setOnClickListener(v -> {
            Intent intent = new Intent(AdminActivity.this, AddStoryActivity.class);
            startActivity(intent);
        });

        btnDelStory = findViewById(R.id.btn_delete_story);
        btnDelStory.setOnClickListener(v -> {
            Intent intent = new Intent(AdminActivity.this, DeleteStoryActivity.class);
            startActivity(intent);
        });

        btnUpDateStory = findViewById(R.id.btn_update_story);
        btnUpDateStory.setOnClickListener(v -> {
            Intent intent = new Intent(AdminActivity.this, UpdateStoryActivity.class);
            startActivity(intent);
        });

        btnLogoutadmin = findViewById(R.id.btn_LogoutAdmin);
        btnLogoutadmin.setOnClickListener(v -> {
            Intent intent = new Intent(AdminActivity.this, MainActivity.class);
            startActivity(intent);
        });


    }

}