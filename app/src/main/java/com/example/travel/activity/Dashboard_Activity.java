package com.example.travel.activity;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.travel.R;
import com.example.travel.database.DatabaseHelper;
import com.example.travel.databinding.ActivityDashboardBinding;
import com.example.travel.model.Trip;
import com.example.travel.database.SharedPrefsHelper;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.List;

public class Dashboard_Activity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;

    ActivityDashboardBinding binding;
    private TripAdapter tripAdapter;
    private List<Trip> tripList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.textViewViewAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Dashboard_Activity.this, Previous_Trips.class);
                startActivity(intent);
            }
        });


        // Initialize the trip list
        tripList = new ArrayList<>();


        binding.createANewTripButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Dashboard_Activity.this, Create_Trip_Activity.class);
                startActivity(intent);
            }
        });


        databaseHelper = new DatabaseHelper(this);


        int userId = SharedPrefsHelper.getInstance(this).getUserId();
        if (userId == -1) {
            Toast.makeText(this, "User ID is not found. Please login again.", Toast.LENGTH_SHORT).show();
            return;
        }

        tripList = databaseHelper.getTripsByUserId(userId);

        tripAdapter = new TripAdapter(this, tripList);
        binding.tripRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        binding.tripRecyclerView.setAdapter(tripAdapter);

        binding.menuIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                binding.drawerLayout.openDrawer(binding.navigationView);
            }
        });


        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, binding.drawerLayout, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        binding.drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        binding.navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.nav_previous_trips:
                        // Handle Previous Trips click
                        startActivity(new Intent(Dashboard_Activity.this, Previous_Trips.class));
                        break;
//                    case R.id.nav_bucket_list:
//                        // Handle My Bucket List click
//                        startActivity(new Intent(Dashboard_Activity.this, BucketListActivity.class));
//                        break;
//                    case R.id.nav_top_reviews:
//                        // Handle Top Reviews click
//                        startActivity(new Intent(Dashboard_Activity.this, TopReviewsActivity.class));
//                        break;
                    case R.id.nav_logout:
                        // Handle Logout click
                        startActivity(new Intent(Dashboard_Activity.this, Login_Activity.class));
                        break;
                }
                binding.drawerLayout.closeDrawers();
                return true;
            }
        });

    }

}
