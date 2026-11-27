package com.example.doctruyen;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.util.Log;


import com.google.android.material.textfield.TextInputLayout;

public class MainActivity extends AppCompatActivity {
 //   Toolbar toolbar;
    EditText editName, editPassword;
    Button btnLogin, btnDangkylogin;
    TextInputLayout txterrName, txterrPass;
    MySQLiteHelper dbHelper;




    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {


        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        //anh xa
        editName = findViewById(R.id.txt_Name);
        editPassword = findViewById(R.id.txt_password);
        btnLogin = findViewById(R.id.btn_Login);
        btnDangkylogin = findViewById(R.id.btn_DangkyLogin);
        txterrName = findViewById(R.id.txt_ErrName);
        txterrPass = findViewById(R.id.txt_ErrPass);

        dbHelper = new MySQLiteHelper(this);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });

        btnDangkylogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent= new Intent(MainActivity.this, RegisterActivity.class);
                startActivity(intent);
            }
        });

        btnLogin.setOnClickListener(view -> {
        loginUser();
        });
    }

    private void loginUser() {
        String username = editName.getText().toString().trim();
        String password = editPassword.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean isValid = dbHelper.checkUser(username, password);
        if (isValid) {
            Toast.makeText(this, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show();

// Lưu tên đăng nhập vào SharedPreferences
            SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("USERNAME", username);
            editor.apply();


            if (username.equals("admin")) {
                startActivity(new Intent(MainActivity.this, AdminActivity.class)); // Chuyển sang màn hình chính
            } else {
                startActivity(new Intent(MainActivity.this, TrangchuActivity.class)); // Chuyển sang màn hình chính
            }
            finish();
        } else {
            Toast.makeText(this, "Sai tên đăng nhập hoặc mật khẩu!", Toast.LENGTH_SHORT).show();
        }
    }

}