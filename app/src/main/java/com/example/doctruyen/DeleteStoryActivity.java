package com.example.doctruyen;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DeleteStoryActivity extends AppCompatActivity {
    private MySQLiteHelper dbHelper;
    private EditText edtStoryTitle;
    private Button btnDeleteStory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_story);

        dbHelper = new MySQLiteHelper(this);
        edtStoryTitle = findViewById(R.id.edtStoryTitle);
        btnDeleteStory = findViewById(R.id.btnDeleteStory);

        btnDeleteStory.setOnClickListener(v -> deleteStoryByTitle());
    }

    private void deleteStoryByTitle() {
        String title = edtStoryTitle.getText().toString().trim();

        if (title.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập tên truyện!", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean success = dbHelper.deleteStoryByTitle(title);

        if (success) {
            Toast.makeText(this, "Xóa truyện thành công!", Toast.LENGTH_SHORT).show();
            Log.d("Debug", "Đã xóa truyện có tên: " + title);
            finish(); // Quay lại màn hình trước
        } else {
            Toast.makeText(this, "Không tìm thấy truyện có tên: " + title, Toast.LENGTH_SHORT).show();
            Log.e("Debug", "Không tìm thấy truyện có tên: " + title);
        }
    }
}
