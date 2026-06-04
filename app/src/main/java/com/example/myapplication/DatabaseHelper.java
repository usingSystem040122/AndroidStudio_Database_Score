package com.example.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;


public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "student.db";
    public static final String DATABASE_TABLE = "student_table";
    public static final String COL1 = "ID";
    public static final String COL2 = "FIRST_NAME";
    public static final String COL3 = "LAST_NAME";
    public static final String COL4 = "SCORE";

    public DatabaseHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, 1);

    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + DATABASE_TABLE + "( "+
                "ID INTEGER PRIMARY KEY AUTOINCREMENT, "+
                "FIRST_NAME TEXT, "+
                "LAST_NAME TEXT, "+
                "SCORE INTEGER)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + DATABASE_TABLE);
        onCreate(db);
    }

    public boolean insertData(String name, String lastName, String Score){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL2, name);
        contentValues.put(COL3, lastName);
        contentValues.put(COL4, Score);
        long inserted = db.insert(DATABASE_TABLE, null, contentValues);
        if(inserted == -1){
            return false;
        }else{
            return true;
        }
    }
}
