package com.s23010777.harvestnet;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "activity.db";

    // User Table
    public static final String TABLE_USER = "users";
    public static final String COL_USER_ID = "UserID";
    public static final String COL_USERNAME = "Username";
    public static final String COL_PASSWORD = "Password";
    public static final String COL_BUSINESS_NAME = "BusinessName";

    // Harvest Table
    public static final String TABLE_HARVEST = "activity_details";
    public static final String COL_HARVEST_ID = "HarvestID";
    public static final String COL_HARVEST_NAME = "HarvestName";
    public static final String COL_HARVEST_AMOUNT = "HarvestAmount";
    public static final String COL_HARVEST_DATE = "HarvestDate";

    // Order Table
    public static final String TABLE_ORDER = "order_details";
    public static final String COL_ORDER_ID = "OrderID";
    public static final String COL_ORDER_TYPE = "OrderType";
    public static final String COL_ORDER_AMOUNT = "AmountKg";
    public static final String COL_ORDER_BUYER = "BuyerName";
    public static final String COL_ORDER_DATE = "OrderDate";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create User Table
        db.execSQL("CREATE TABLE " + TABLE_USER + " (" +
                COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_USERNAME + " TEXT UNIQUE, " +
                COL_PASSWORD + " TEXT, " +
                COL_BUSINESS_NAME + " TEXT)");

        // Create Harvest Table with date
        db.execSQL("CREATE TABLE " + TABLE_HARVEST + " (" +
                COL_HARVEST_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_HARVEST_NAME + " TEXT, " +
                COL_HARVEST_AMOUNT + " INTEGER, " +
                COL_HARVEST_DATE + " DATETIME DEFAULT CURRENT_TIMESTAMP)");

        // Create Order Table with date
        db.execSQL("CREATE TABLE " + TABLE_ORDER + " (" +
                COL_ORDER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_ORDER_TYPE + " TEXT, " +
                COL_ORDER_AMOUNT + " INTEGER, " +
                COL_ORDER_BUYER + " TEXT, " +
                COL_ORDER_DATE + " DATETIME DEFAULT CURRENT_TIMESTAMP)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_HARVEST);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDER);
        onCreate(db);
    }

    // -------- User Table CRUD --------

    public boolean insertUser(String username, String password, String businessName) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USERNAME, username);
        values.put(COL_PASSWORD, password);
        values.put(COL_BUSINESS_NAME, businessName);
        return db.insert(TABLE_USER, null, values) != -1;
    }

    public boolean isUsernameTaken(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USER + " WHERE " + COL_USERNAME + " = ?", new String[]{username});
        boolean exists = cursor.moveToFirst();
        cursor.close();
        return exists;
    }

    public boolean checkUserCredentials(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USER + " WHERE " + COL_USERNAME + " = ? AND " + COL_PASSWORD + " = ?", new String[]{username, password});
        boolean valid = cursor.moveToFirst();
        cursor.close();
        return valid;
    }

    // -------- Harvest CRUD --------

    public boolean insertHarvest(String name, String amount) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_HARVEST_NAME, name);
        values.put(COL_HARVEST_AMOUNT, amount);
        // Date uses DEFAULT CURRENT_TIMESTAMP
        return db.insert(TABLE_HARVEST, null, values) != -1;
    }

    public Cursor getAllHarvests() {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_HARVEST, null);
    }

    public boolean updateHarvest(String id, String name, String amount) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_HARVEST_NAME, name);
        values.put(COL_HARVEST_AMOUNT, amount);
        db.update(TABLE_HARVEST, values, COL_HARVEST_ID + " = ?", new String[]{id});
        return true;
    }

    public int deleteHarvest(String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_HARVEST, COL_HARVEST_ID + " = ?", new String[]{id});
    }

    // -------- Order CRUD --------

    public boolean insertOrder(String type, String amount, String buyer) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_ORDER_TYPE, type);
        values.put(COL_ORDER_AMOUNT, amount);
        values.put(COL_ORDER_BUYER, buyer);
        // Date uses DEFAULT CURRENT_TIMESTAMP
        return db.insert(TABLE_ORDER, null, values) != -1;
    }

    public Cursor getAllOrders() {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_ORDER, null);
    }

    public boolean updateOrder(String id, String type, String amount, String buyer) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_ORDER_TYPE, type);
        values.put(COL_ORDER_AMOUNT, amount);
        values.put(COL_ORDER_BUYER, buyer);
        db.update(TABLE_ORDER, values, COL_ORDER_ID + " = ?", new String[]{id});
        return true;
    }

    public int deleteOrder(String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_ORDER, COL_ORDER_ID + " = ?", new String[]{id});
    }
}