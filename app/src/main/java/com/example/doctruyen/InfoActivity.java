package com.example.doctruyen;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class InfoActivity extends AppCompatActivity {

    Button btninfo, bntlogout;
    private ImageView imgAvatar;
    private static final int PICK_IMAGE_REQUEST = 1;
    Toolbar toolbar;
    TextView txt_nameinfor;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_info);

        txt_nameinfor = findViewById(R.id.txt_Nameinfor);
        btninfo = findViewById(R.id.ourinfo);
        bntlogout = findViewById(R.id.logout);
        imgAvatar = findViewById(R.id.img_Avatar);

        Log.d("DEBUG", "Ảnh đang hiển thị: " + imgAvatar.getDrawable());

        // Xử lý đăng xuất
        bntlogout.setOnClickListener(v -> {
            Intent intent = new Intent(InfoActivity.this, MainActivity.class);
            startActivity(intent);
        });

        // Xử lý mở thông tin
        btninfo.setOnClickListener(v -> {
            Intent intent = new Intent(InfoActivity.this, OurInfoActivity.class);
            startActivity(intent);
        });

        // Lấy username từ SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        String user_name = sharedPreferences.getString("USERNAME", "Khách");
        txt_nameinfor.setText(user_name);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        addControls();
        setSupportActionBar(toolbar);

        // Lay avatar từ SharedPreferences hoac đặt ảnh mac đinh
        SharedPreferences sharedPref = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        String avatarPath = sharedPref.getString("AVATAR_PATH", null);

        if (avatarPath != null) {
            imgAvatar.setImageURI(Uri.parse(avatarPath));
        } else {
            imgAvatar.setImageResource(R.drawable.ic_lumpy); // Ảnh mặc định
            Log.d("DEBUG", "Đang hiển thị ảnh mặc định");
        }

        // Xử lý khi bấm vào ảnh để đổi
        imgAvatar.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.setType("image/*");
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            startActivityForResult(intent, PICK_IMAGE_REQUEST);
        });
    }




    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        String mnTitle= (String) item.getTitleCondensed();
        if (mnTitle.equals( "Home" )) {
            Intent intent= new Intent(InfoActivity.this, TrangchuActivity.class);
            startActivity(intent);
        }




        return super.onOptionsItemSelected(item);
    }
    private void addControls(){
        toolbar = findViewById(R.id.toolbar);

    }


@Override
protected void onActivityResult(int requestCode, int resultCode, Intent data) {
    super.onActivityResult(requestCode, resultCode, data);

    if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null) {
        Uri selectedImageUri = data.getData();

        if (selectedImageUri != null) {
            // Cấp quyền truy cập vĩnh viễn cho URI
            getContentResolver().takePersistableUriPermission(selectedImageUri, Intent.FLAG_GRANT_READ_URI_PERMISSION);

            // Hiển thị ảnh lên ImageView
            imgAvatar.setImageURI(selectedImageUri);

            // Lưu đường dẫn ảnh vào SharedPreferences
            SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("AVATAR_PATH", selectedImageUri.toString());
            editor.apply();
        }
    }
}


}