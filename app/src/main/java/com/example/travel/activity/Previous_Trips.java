package com.example.travel.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Toast;

import com.example.travel.R;
import com.example.travel.database.DatabaseHelper;
import com.example.travel.database.SharedPrefsHelper;
import com.example.travel.model.Trip;

import java.util.List;

public class Previous_Trips extends AppCompatActivity {

    private RecyclerView previousTripsRecyclerView;
    private TripAdapter tripAdapter;
    private List<Trip> tripList;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_previous_trips);

        previousTripsRecyclerView = findViewById(R.id.previous_trips_recycler_view);
        databaseHelper = new DatabaseHelper(this);

        int userId = SharedPrefsHelper.getInstance(this).getUserId();
        if (userId == -1) {
            Toast.makeText(this, "User ID is not found. Please login again.", Toast.LENGTH_SHORT).show();
            return;
        }


        tripList = databaseHelper.getTripsByUserId(userId);
        tripAdapter = new TripAdapter(this, tripList);

        // Set up the RecyclerView with a GridLayoutManager
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2); // 2 columns
        previousTripsRecyclerView.setLayoutManager(gridLayoutManager);
        previousTripsRecyclerView.setAdapter(tripAdapter);
    }
}