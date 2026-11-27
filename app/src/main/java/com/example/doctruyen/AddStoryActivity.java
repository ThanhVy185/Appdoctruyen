package com.example.doctruyen;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddStoryActivity extends AppCompatActivity {

    private int[] imageIds = {R.drawable.troianime,
            R.drawable.tr__chi_m_thc_cao_cp, R.drawable.congchuatoccam,
            R.drawable.fairytail,R.drawable.songoal, R.drawable.yuri,
            R.drawable.hocviensieuanhhung}; // Ảnh trong drawable
    private ImageView selectedImageView;
    private int selectedImageResource = R.drawable.troianime; // Mặc định ảnh đầu tiên
    Button btnsaveStory;
    Spinner Spinner;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_story);
        btnsaveStory = findViewById(R.id.btnSaveStory);

        Spinner spinnerImages = findViewById(R.id.spinner_images);
        selectedImageView = findViewById(R.id.selected_image);

        // Dùng Custom Adapter để hiển thị ảnh trong Spinner
        ImageSpinnerAdapter adapter = new ImageSpinnerAdapter(this, imageIds);
        spinnerImages.setAdapter(adapter);

        // Xử lý khi chọn ảnh
        spinnerImages.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedImageResource = imageIds[position];
                selectedImageView.setImageResource(selectedImageResource);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });




        btnsaveStory.setOnClickListener(v -> {
            String title = ((EditText) findViewById(R.id.edtTitle)).getText().toString().trim();
            String content = ((EditText) findViewById(R.id.edtContent)).getText().toString().trim();

            if (title.isEmpty() || content.isEmpty()) {
                Toast.makeText(AddStoryActivity.this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            // Thêm truyện vào database
            MySQLiteHelper dbHelper = new MySQLiteHelper(this);
            boolean success = dbHelper.addStory (title, "Unknown Author", content, String.valueOf(selectedImageResource));

            if (success) {
                Toast.makeText(AddStoryActivity.this, "Thêm truyện thành công!", Toast.LENGTH_SHORT).show();
                finish(); // Quay lại màn hình trước
            } else {
                Toast.makeText(AddStoryActivity.this, "Lỗi khi thêm truyện!", Toast.LENGTH_SHORT).show();
            }
        });

    }

    public int getSelectedImageResource() {
        return selectedImageResource;
    }




}
