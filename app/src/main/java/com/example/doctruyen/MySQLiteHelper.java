package com.example.doctruyen;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;


import java.util.ArrayList;
import java.util.List;

public class MySQLiteHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "UserDatabase.db";
    private static final int DATABASE_VERSION = 3;
    private static final String TABLE_USERS = "users";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_PASSWORD = "password";
    private static final String TABLE_STORIES = "stories";
    private static final String COLUMN_STORY_ID = "story_id";
    private static final String COLUMN_TITLE = "title";
    private static final String COLUMN_AUTHOR = "author";
    private static final String COLUMN_CONTENT = "content";
    private static final String COLUMN_IMAGEPATH = "imagePath";

    // Thêm cột lưu ảnh
    private static final String COLUMN_IMAGE_PATH = "imagePath";

    public MySQLiteHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {


        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + " ("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " // khoa chinh tu dong tang
                + COLUMN_USERNAME + " TEXT UNIQUE, "
                + COLUMN_PASSWORD + " TEXT)";
        db.execSQL(CREATE_USERS_TABLE);

        String CREATE_STORIES_TABLE = "CREATE TABLE " + TABLE_STORIES + " ("
                + COLUMN_STORY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " // khoa chinh tu dong tang
                + COLUMN_TITLE + " TEXT, "
                + COLUMN_AUTHOR + " TEXT, "
                + COLUMN_CONTENT + " TEXT,"
                + COLUMN_IMAGEPATH + " TEXT)";


        db.execSQL(CREATE_STORIES_TABLE);



    }


    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            db.execSQL("ALTER TABLE " + TABLE_USERS + " ADD COLUMN role TEXT NOT NULL DEFAULT 'user'");
        }
        if (oldVersion < 3) {
            db.execSQL("ALTER TABLE " + TABLE_STORIES + " ADD COLUMN " + COLUMN_IMAGE_PATH + " TEXT");
        }
    }


    // Thêm tài khoản mới
    public boolean registerUser(String username, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USERNAME, username);
        values.put(COLUMN_PASSWORD, password);

        long result = db.insert(TABLE_USERS, null, values);
        db.close();
        return result != -1;
    }

    // Kiểm tra đăng nhập
    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE " + COLUMN_USERNAME + "=? AND " + COLUMN_PASSWORD + "=?",
                new String[]{username, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }

    // Cập nhật mật khẩu người dùng
    public boolean updateUserPassword(String username, String newPassword) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_PASSWORD, newPassword);

        int rowsAffected = db.update(TABLE_USERS, values, COLUMN_USERNAME + "=?", new String[]{username});
        db.close();
        return rowsAffected > 0;
    }

    // Thêm truyện mới
    // Thêm truyện mới (cho phép author có giá trị mặc định)
    public boolean addStory(String title, String content, String image) {
        return addStory(title, "Unknown Author", content, image);
    }

    // Hàm addStory gốc với 4 tham số
    public boolean addStory(String title, String author, String content, String image) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, title);
        values.put(COLUMN_AUTHOR, author);
        values.put(COLUMN_CONTENT, content);
        values.put(COLUMN_IMAGE_PATH, image); // Lưu ảnh dưới dạng chuỗi Base64

        long result = -1;
        try {
            result = db.insert(TABLE_STORIES, null, values);
            Log.d("SQLite", "Thêm truyện thành công, ID: " + result);
        } catch (Exception e) {
            Log.e("SQLite", "Lỗi khi thêm truyện: " + e.getMessage());
        } finally {
            if (db != null && db.isOpen()) {
                db.close();
            }
        }
        return result != -1;
    }



    // Cập nhật truyện

    public boolean updateStoryByTitle(String oldTitle, String newTitle, String newContent) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, newTitle);
        values.put(COLUMN_CONTENT, newContent);

        if (newContent != null && !newContent.trim().isEmpty()) {
            values.put(COLUMN_CONTENT, newContent);
        }

        int rowsAffected = db.update(TABLE_STORIES, values, COLUMN_TITLE + "=?", new String[]{oldTitle});
        db.close();
        return rowsAffected > 0;
    }

    public String getContentByTitle(String title) {
        SQLiteDatabase db = this.getReadableDatabase();
        String content = null;

        Cursor cursor = db.rawQuery("SELECT " + COLUMN_CONTENT + " FROM " + TABLE_STORIES + " WHERE " + COLUMN_TITLE + " = ?", new String[]{title});
        if (cursor != null && cursor.moveToFirst()) {
            content = cursor.getString(0); // Lấy nội dung từ cột đầu tiên
            cursor.close();
        }
        db.close();
        return content;
    }


    // Xóa truyện
    public boolean deleteStory(int storyId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsDeleted = db.delete(TABLE_STORIES, COLUMN_STORY_ID + "=?", new String[]{String.valueOf(storyId)});
        db.close();
        return rowsDeleted > 0;
    }

    // Lấy danh sách truyện

    public List<Story> getAllStories() {
        List<Story> storyList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_STORIES, null);

        if (cursor.moveToFirst()) {
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE));

                String content = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CONTENT));
                int imagePath = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IMAGE_PATH));

                storyList.add(new Story(name, imagePath, content));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return storyList;
    }




    // xóa truyện
    public boolean deleteStoryByTitle(String title) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsDeleted = db.delete(TABLE_STORIES, COLUMN_TITLE + "=?", new String[]{title});
        db.close();
        return rowsDeleted > 0;
    }


    private static final String CREATE_TABLE_STORIES = "CREATE TABLE stories (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "title TEXT, " +
            "content TEXT, " +
            "image TEXT)"; // Thêm cột image



}
