package com.example.studentmanager;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "student.db";
    private static final int DB_VERSION = 1;

    public static final String TABLE_NAME = "students";
    public static final String COL_ID = "id";
    public static final String COL_NAME = "name";
    public static final String COL_EMAIL = "email";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    // Tạo bảng
    @Override
    public void onCreate(SQLiteDatabase db) {

        String sql = "CREATE TABLE " + TABLE_NAME + "("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COL_NAME + " TEXT,"
                + COL_EMAIL + " TEXT)";

        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // =============================
    // CREATE (Thêm sinh viên)
    // =============================
    public void addStudent(String name, String email) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_EMAIL, email);

        db.insert(TABLE_NAME, null, values);
        db.close();
    }

    // =============================
    // READ (Lấy danh sách sinh viên)
    // =============================
    public ArrayList<Student> getAllStudents() {

        ArrayList<Student> list = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);

        if (cursor.moveToFirst()) {

            do {

                int id = cursor.getInt(0);
                String name = cursor.getString(1);
                String email = cursor.getString(2);

                list.add(new Student(id, name, email));

            } while (cursor.moveToNext());
        }

        cursor.close();
        return list;
    }

    // =============================
    // UPDATE
    // =============================
    public void updateStudent(int id, String name, String email) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_EMAIL, email);

        db.update(TABLE_NAME, values, "id=?", new String[]{String.valueOf(id)});

        db.close();
    }

    // =============================
    // DELETE
    // =============================
    public void deleteStudent(int id) {

        SQLiteDatabase db = this.getWritableDatabase();

        db.delete(TABLE_NAME, "id=?", new String[]{String.valueOf(id)});

        db.close();
    }
}