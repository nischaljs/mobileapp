package com.example.sqllitedatabase;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.ContentView;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class MyDbHelper extends SQLiteOpenHelper {
    //create database if there no any db else do nothings
    public  MyDbHelper(@Nullable Context context){
        super(context, "myDb",null,1);
    }
    //creating table
    @Override
    public void onCreate(SQLiteDatabase db) {
    db.execSQL("Create Table Student(name varchar(50) primary key, phone varchar(20) not null)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
    db.execSQL("Drop Table If Exists Student");
    onCreate(db);
    }


    public  boolean insertData(Student std){
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", std.name);
        values.put("phone", std.Phone);
        long count=db.insert("Student",null, values);
        db.close();
        return count>0;
    }

  public   void updateData(Student std){

    }

    public ArrayList<Student> getStudent(){
        ArrayList<Student> list = new ArrayList<>();
        return list;
    }
}
