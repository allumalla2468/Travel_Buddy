package com.example.travel.database;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;

import com.example.travel.model.Trip;
import com.example.travel.model.User;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "travel.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_USER = "user";
    private static final String COLUMN_USER_ID = "id";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_PHONE = "phone_number";

    private static final String TABLE_TRIP = "trip";
    private static final String COLUMN_TRIP_ID = "trip_id";
    private static final String COLUMN_USER_ID_FK = "user_id";
    private static final String COLUMN_TRIP_NAME = "trip_name";
    private static final String COLUMN_ORIGIN = "origin";
    private static final String COLUMN_DEVIATION = "deviation";
    private static final String COLUMN_DESTINATION = "destination";
    private static final String COLUMN_START_DATE = "start_date";
    private static final String COLUMN_END_DATE = "end_date";
    private static final String COLUMN_DESCRIPTION = "description";
    private static final String COLUMN_REVIEW = "review";
    private static final String COLUMN_FEEL = "feel";
    private static final String COLUMN_PHOTO = "photo";


    private static final String TABLE_IMAGES = "trip_images";
    private static final String COLUMN_IMAGE_ID = "image_id";
    private static final String COLUMN_TRIP_ID_FK = "trip_id";
    private static final String COLUMN_IMAGE_DATA = "image_data";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create user table
        String CREATE_USER_TABLE = "CREATE TABLE " + TABLE_USER + "("
                + COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_USERNAME + " TEXT,"
                + COLUMN_PASSWORD + " TEXT,"
                + COLUMN_PHONE + " TEXT"
                + ")";
        db.execSQL(CREATE_USER_TABLE);

        // Create trip table
        String CREATE_TRIP_TABLE = "CREATE TABLE " + TABLE_TRIP + "("
                + COLUMN_TRIP_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_USER_ID_FK + " INTEGER,"
                + COLUMN_TRIP_NAME + " TEXT,"
                + COLUMN_ORIGIN + " TEXT,"
                + COLUMN_DEVIATION + " TEXT,"
                + COLUMN_DESTINATION + " TEXT,"
                + COLUMN_START_DATE + " TEXT,"
                + COLUMN_END_DATE + " TEXT,"
                + COLUMN_DESCRIPTION + " TEXT,"
                + COLUMN_REVIEW + " TEXT,"
                + COLUMN_FEEL + " TEXT,"
                + COLUMN_PHOTO + " BLOB,"
                + " FOREIGN KEY (" + COLUMN_USER_ID_FK + ") REFERENCES " + TABLE_USER + "(" + COLUMN_USER_ID + ")"
                + ")";
        db.execSQL(CREATE_TRIP_TABLE);

        // Create images table
        String CREATE_IMAGES_TABLE = "CREATE TABLE " + TABLE_IMAGES + "("
                + COLUMN_IMAGE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_TRIP_ID_FK + " INTEGER,"
                + COLUMN_IMAGE_DATA + " BLOB,"
                + " FOREIGN KEY (" + COLUMN_TRIP_ID_FK + ") REFERENCES " + TABLE_TRIP + "(" + COLUMN_TRIP_ID + ")"
                + ")";
        db.execSQL(CREATE_IMAGES_TABLE);
    }



    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TRIP);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_IMAGES);
        onCreate(db);
    }

    public boolean addUser(String username, String password, String phoneNumber) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USERNAME, username);
        values.put(COLUMN_PASSWORD, password);
        values.put(COLUMN_PHONE, phoneNumber);

        long result = db.insert(TABLE_USER, null, values);
        db.close();
        return result != -1;
    }

    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_USER_ID};
        String selection = COLUMN_USERNAME + " = ? AND " + COLUMN_PASSWORD + " = ?";
        String[] selectionArgs = {username, password};

        Cursor cursor = db.query(TABLE_USER, columns, selection, selectionArgs, null, null, null);
        int cursorCount = cursor.getCount();
        cursor.close();
        db.close();

        return cursorCount > 0;
    }

    public int getUserIdByUsername(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_USER_ID};
        String selection = COLUMN_USERNAME + " = ?";
        String[] selectionArgs = {username};

        Cursor cursor = db.query(TABLE_USER, columns, selection, selectionArgs, null, null, null);
        int userId = -1;
        if (cursor.moveToFirst()) {
            userId = cursor.getInt(cursor.getColumnIndex(COLUMN_USER_ID));
        }
        cursor.close();
        db.close();

        return userId;
    }

    public List<Trip> getTripsByUserId(int userId) {
        List<Trip> trips = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String selection = COLUMN_USER_ID_FK + " = ?";
        String[] selectionArgs = {String.valueOf(userId)};

        Cursor cursor = db.query(TABLE_TRIP, null, selection, selectionArgs, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                int tripId = cursor.getInt(cursor.getColumnIndex(COLUMN_TRIP_ID));
                String tripName = cursor.getString(cursor.getColumnIndex(COLUMN_TRIP_NAME));
                String origin = cursor.getString(cursor.getColumnIndex(COLUMN_ORIGIN));
                String deviation = cursor.getString(cursor.getColumnIndex(COLUMN_DEVIATION));
                String destination = cursor.getString(cursor.getColumnIndex(COLUMN_DESTINATION));
                String startDate = cursor.getString(cursor.getColumnIndex(COLUMN_START_DATE));
                String endDate = cursor.getString(cursor.getColumnIndex(COLUMN_END_DATE));
                String description = cursor.getString(cursor.getColumnIndex(COLUMN_DESCRIPTION));
                String review = cursor.getString(cursor.getColumnIndex(COLUMN_REVIEW));
                String feel = cursor.getString(cursor.getColumnIndex(COLUMN_FEEL));
                byte[] photo = cursor.getBlob(cursor.getColumnIndex(COLUMN_PHOTO));

                trips.add(new Trip(tripId, userId, tripName, origin, deviation, destination, startDate, endDate, description, review, feel, photo));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();

        if (cursor != null) {
            Log.d("Cursor Columns", Arrays.toString(cursor.getColumnNames()));
        }

        return trips;
    }


    public boolean addTrip(int userId, String tripName, String origin, String deviation, String destination, String startDate, String endDate, String description, String review, String feel, ArrayList<byte[]> photosByteArrayList) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_USER_ID_FK, userId);
        contentValues.put(COLUMN_TRIP_NAME, tripName);
        contentValues.put(COLUMN_ORIGIN, origin);
        contentValues.put(COLUMN_DEVIATION, deviation);
        contentValues.put(COLUMN_DESTINATION, destination);
        contentValues.put(COLUMN_START_DATE, startDate);
        contentValues.put(COLUMN_END_DATE, endDate);
        contentValues.put(COLUMN_DESCRIPTION, description);
        contentValues.put(COLUMN_REVIEW, review);
        contentValues.put(COLUMN_FEEL, feel);

        long result = db.insert(TABLE_TRIP, null, contentValues);
        if (result == -1) {
            return false;
        }

        long tripId = result;
        for (byte[] photo : photosByteArrayList) {
            ContentValues imageContentValues = new ContentValues();
            imageContentValues.put(COLUMN_TRIP_ID_FK, tripId);
            imageContentValues.put(COLUMN_IMAGE_DATA, photo);
            long imageResult = db.insert(TABLE_IMAGES, null, imageContentValues);
            if (imageResult == -1) {
                return false;
            }
        }
        return true;
    }

    public Cursor getTripDetails(long tripId) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_TRIP + " WHERE " + COLUMN_TRIP_ID + " = ?";
        return db.rawQuery(query, new String[]{String.valueOf(tripId)});
    }

    public ArrayList<Bitmap> getTripImages(long tripId) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT " + COLUMN_IMAGE_DATA + " FROM " + TABLE_IMAGES + " WHERE " + COLUMN_TRIP_ID_FK + " = ?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(tripId)});

        ArrayList<Bitmap> images = new ArrayList<>();
        if (cursor != null) {
            while (cursor.moveToNext()) {
                byte[] imageData = cursor.getBlob(cursor.getColumnIndex(COLUMN_IMAGE_DATA));
                Bitmap bitmap = BitmapFactory.decodeByteArray(imageData, 0, imageData.length);
                images.add(bitmap);
            }
            cursor.close();
        }
        return images;
    }

    public boolean addImageToTrip(long tripId, byte[] imageData) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues imageContentValues = new ContentValues();
        imageContentValues.put(COLUMN_TRIP_ID_FK, tripId);
        imageContentValues.put(COLUMN_IMAGE_DATA, imageData);
        long imageResult = db.insert(TABLE_IMAGES, null, imageContentValues);
        db.close();
        return imageResult != -1;
    }


}
