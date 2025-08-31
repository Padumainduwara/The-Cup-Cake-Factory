package com.example.myapplication.DBClass;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBConnector extends SQLiteOpenHelper
{

    public DBConnector(Context context)
    {
        super(context,"DBEg_5",null,1);
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("create table UserInfo (UserID VARCHAR PRIMARY KEY NOT NULL,Password VARCHAR,UserType VARCHAR)");
        db.execSQL("create table CategoryTable (CategoryID VARCHAR PRIMARY KEY NOT NULL,CategoryName VARCHAR)");
        db.execSQL("create table ProductTable (ProductID VARCHAR PRIMARY KEY NOT NULL, ProductName VARCHAR,CategoryID VARCHAR, Price INTEGER, Quantity INTEGER,FOREIGN KEY(CategoryID) REFERENCES CategoryTable(CategoryID))");
        db.execSQL("create table InvoiceTable (InvoiceID VARCHAR PRIMARY KEY NOT NULL,ProductID VARCHAR,Quantity INTEGER,Total INTEGER,FOREIGN KEY(ProductID) REFERENCES ProductTable(ProductID))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
