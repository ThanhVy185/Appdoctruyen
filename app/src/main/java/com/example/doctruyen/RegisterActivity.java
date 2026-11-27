package com.example.doctruyen;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegisterActivity extends AppCompatActivity {
  //  Toolbar toolbar;
    EditText  nameregister, pass, passagain;
    private MySQLiteHelper dbHelper;
    RadioGroup Radiogroup;
    RadioButton radioNam, radioNu;
    Button dangkyregister, loginregister;

    @SuppressLint({"MissingInflatedId", "WrongViewCast"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        nameregister = findViewById(R.id.Name_Register);
        pass = findViewById(R.id.Pass_Register);
        passagain = findViewById(R.id.Pass_again_Register);
        dbHelper = new MySQLiteHelper(this);
        radioNam = findViewById(R.id.radio_Nam);
        radioNu = findViewById(R.id.radio_Nu);
        Radiogroup = findViewById(R.id.radiogroup);
        Radiogroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.radio_Nam) {
                    // Đã chọn Nam
                } else if (checkedId == R.id.radio_Nu) {
                    // Đã chọn Nữ
                }
            }
        });


        dangkyregister = findViewById(R.id.btn_DangkyRegister);


        loginregister = findViewById(R.id.btn_LoginRegister);
        loginregister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent= new Intent(RegisterActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });







        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
       // addControls();
      //  setSupportActionBar(toolbar);
        handleEvents();
    }

    private void handleEvents() {
//   btn_Dangky.setOnClickListener(new View.OnClickListener() {
        //      @Override
        //     public void onClick(View v) {
        //      saveData(); // Gọi saveData() khi bấm nút Đăng ký }

        dangkyregister.setOnClickListener(new View.OnClickListener() {
//            boolean isValid=true;
            @Override
            public void onClick(View view) {
                registerUser();
//                saveData();
//                if (isValid){
//                    Toast.makeText(RegisterActivity.this,"DANG NHAP THANH CONG", Toast.LENGTH_LONG).show();
//                    Intent intent= new Intent(RegisterActivity.this, TrangchuActivity.class);
//                    startActivity(intent);
//
//                }
            }

        });
    }

/*
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        String mnTitle= (String) item.getTitleCondensed();
        if (mnTitle.equals( "Home" )) {
            Intent intent= new Intent(RegisterActivity.this, MainActivity.class);
            startActivity(intent);
        }
        else if (mnTitle.equals( "Help" )) {
            Intent intent= new Intent(RegisterActivity.this, InfoActivity.class);

            startActivity(intent);
        }

        return super.onOptionsItemSelected(item);
    }
*/
private void registerUser() {
    String username = nameregister.getText().toString().trim();
    String password = pass.getText().toString().trim();
    String confirmPassword = passagain.getText().toString().trim();

    if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
        Toast.makeText(this, "Vui lòng điền đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
        return;
    }

    if (!password.equals(confirmPassword)) {
        Toast.makeText(this, "Mật khẩu xác nhận không khớp!", Toast.LENGTH_SHORT).show();
        return;
    }

    boolean isRegistered = dbHelper.registerUser(username, password);
    if (isRegistered) {
        Toast.makeText(this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show();
        startActivity(new Intent(RegisterActivity.this, MainActivity.class));
        finish();
    } else {
        Toast.makeText(this, "Tên người dùng đã tồn tại!", Toast.LENGTH_SHORT).show();
    }
}
    private void saveData(){
        String _u=nameregister.getText().toString();
        String _pa=pass.getText().toString();
        SharedPreferences sharedPref=getSharedPreferences("data_Login", MODE_PRIVATE);
        SharedPreferences.Editor editor=sharedPref.edit();
        editor.putString("user_name",_u);
        editor.putString("Password", _pa);
        editor.apply();
    }




/*
    private void addControls(){
        toolbar = findViewById(R.id.toolbar);


    } */

}