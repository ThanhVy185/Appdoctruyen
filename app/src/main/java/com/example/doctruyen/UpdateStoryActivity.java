package com.example.doctruyen;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class UpdateStoryActivity extends AppCompatActivity {

    private EditText edtOldTitle, edtNewTitle, edtNewContent;
    private Button btnUpdateStory;
    private MySQLiteHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_story);

        edtOldTitle = findViewById(R.id.edtOldTitle);
        edtNewTitle = findViewById(R.id.edtNewTitle);
        edtNewContent = findViewById(R.id.edtNewContent);
        btnUpdateStory = findViewById(R.id.btnUpdateStory);

        dbHelper = new MySQLiteHelper(this);

        btnUpdateStory.setOnClickListener(v -> {
            String oldTitle = edtOldTitle.getText().toString().trim();
            String newTitle = edtNewTitle.getText().toString().trim();
            String newContent = edtNewContent.getText().toString().trim();



            if (oldTitle.isEmpty() || newTitle.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin tên truyện!", Toast.LENGTH_SHORT).show();
                return;
            }



            // Nếu ô nội dung bị trống, giữ nguyên nội dung cũ
            String existingContent = dbHelper.getContentByTitle(oldTitle);
            if (newContent.isEmpty()) {
                newContent = existingContent;
            }

            boolean success = dbHelper.updateStoryByTitle(oldTitle, newTitle, newContent);
            if (success) {
                Toast.makeText(this, "Cập nhật truyện thành công!", Toast.LENGTH_SHORT).show();
                finish(); // Quay về màn hình trước
            } else {
                Toast.makeText(this, "Lỗi: Không tìm thấy truyện!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
