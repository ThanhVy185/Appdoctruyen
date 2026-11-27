package com.example.doctruyen;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.view.MenuItem;
import android.widget.TextView;

public class OurInfoActivity extends AppCompatActivity {
    Toolbar toolbar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_our_info);

        // Tham chiếu đến TextView
        TextView tvMember1 = findViewById(R.id.tvMember1);
        TextView tvMember2 = findViewById(R.id.tvMember2);
        TextView tvMember3 = findViewById(R.id.tvMember3);

        // Gán thông tin thành viên
//        tvMember1.setText("Đặng Thị Tuyết Trinh - Thiết kế Layout");
//        tvMember2.setText("Nguyễn Trà Thanh Vy - Khởi tạo các chức năng");
//        tvMember3.setText("Trần Thanh Sang - Database");
        addControls();
        setSupportActionBar(toolbar);
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        String mnTitle= (String) item.getTitleCondensed();
        if (mnTitle.equals( "Home" )) {
            Intent intent= new Intent(OurInfoActivity.this, TrangchuActivity.class);
            startActivity(intent);
        }

        return super.onOptionsItemSelected(item);
    }
    private void addControls(){
        toolbar = findViewById(R.id.toolbar);

    }

}
