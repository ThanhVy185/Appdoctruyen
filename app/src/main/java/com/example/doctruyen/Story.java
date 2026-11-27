package com.example.doctruyen;

public class Story {
    private String name;
    private int imageResId; // Giữ nguyên kiểu int để lưu resource ID
    private String content;


    public Story(String name, int imageResId, String content) { // Sửa lại kiểu dữ liệu của imageResId thành int
        this.name = name;
        this.imageResId = imageResId;
        this.content = content;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getImageResId() { // Đổi tên phương thức để tránh nhầm lẫn với Bitmap
        return imageResId;
    }

    public String getContent() {
        return content;
    }
}
