package com.example.travel.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.travel.R;
import com.example.travel.databinding.ActivityReviewBinding;

public class Review_Activity extends AppCompatActivity {

    ActivityReviewBinding binding;
    private String tripName, origin, deviation, destination, startDate, endDate, description;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityReviewBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Intent intent = getIntent();
        tripName = intent.getStringExtra("tripName");
        origin = intent.getStringExtra("origin");
        deviation = intent.getStringExtra("deviation");
        destination = intent.getStringExtra("destination");
        startDate = intent.getStringExtra("startDate");
        endDate = intent.getStringExtra("endDate");
        description = intent.getStringExtra("description");


        binding.originReview.setText(origin + "  To  " + destination);
        binding.descriptionReview.setText(description);
        binding.startNameReview.setText(origin);
        binding.endNameReview.setText(destination);
        binding.startDateReview.setText(startDate);
        binding.endDateReview.setText(endDate);

        // Set click listeners
        binding.myReviewsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Show my_review_layout
                binding.myReviewLayout.setVisibility(View.VISIBLE);

                // Hide add_review_layout
                binding.addReviewLayout.setVisibility(View.GONE);


                binding.myReviewsButton.setBackgroundDrawable(getResources().getDrawable(R.drawable.review_bacgound));
                binding.myReviewsButton.setTextColor(getResources().getColor(R.color.white));
                binding.allReviewsButton.setBackgroundDrawable(getResources().getDrawable(R.drawable.transprant_review_background));
                binding.allReviewsButton.setTextColor(getResources().getColor(R.color.blue));
                binding.addReviewButton.setBackgroundDrawable(getResources().getDrawable(R.drawable.transprant_review_background));
                binding.addReviewButton.setTextColor(getResources().getColor(R.color.blue));
            }
        });

        binding.allReviewsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Show my_review_layout
                binding.myReviewLayout.setVisibility(View.VISIBLE);

                // Hide add_review_layout
                binding.addReviewLayout.setVisibility(View.GONE);

                binding.allReviewsButton.setBackgroundDrawable(getResources().getDrawable(R.drawable.review_bacgound));
                binding.allReviewsButton.setTextColor(getResources().getColor(R.color.white));
                binding.myReviewsButton.setBackgroundDrawable(getResources().getDrawable(R.drawable.transprant_review_background));
                binding.myReviewsButton.setTextColor(getResources().getColor(R.color.blue));
                binding.addReviewButton.setBackgroundDrawable(getResources().getDrawable(R.drawable.transprant_review_background));
                binding.addReviewButton.setTextColor(getResources().getColor(R.color.blue));
            }
        });

        binding.addReviewButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Hide my_review_layout
                binding.myReviewLayout.setVisibility(View.GONE);

                // Show add_review_layout
                binding.addReviewLayout.setVisibility(View.VISIBLE);

                binding.addReviewButton.setBackgroundDrawable(getResources().getDrawable(R.drawable.review_bacgound));
                binding.addReviewButton.setTextColor(getResources().getColor(R.color.white));
                binding.myReviewsButton.setBackgroundDrawable(getResources().getDrawable(R.drawable.transprant_review_background));
                binding.myReviewsButton.setTextColor(getResources().getColor(R.color.blue));
                binding.allReviewsButton.setBackgroundDrawable(getResources().getDrawable(R.drawable.transprant_review_background));
                binding.allReviewsButton.setTextColor(getResources().getColor(R.color.blue));
            }
        });

        binding.add.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {

                Intent intent = new Intent(Review_Activity.this, Dashboard_Activity.class);
                intent.putExtra("tripName", getIntent().getStringExtra("tripName"));
                intent.putExtra("origin", getIntent().getStringExtra("origin"));
                intent.putExtra("deviation", getIntent().getStringExtra("deviation"));
                intent.putExtra("destination", getIntent().getStringExtra("destination"));
                intent.putExtra("startDate", getIntent().getStringExtra("startDate"));
                intent.putExtra("endDate", getIntent().getStringExtra("endDate"));
                intent.putExtra("description", getIntent().getStringExtra("description"));
                startActivity(intent);

            }
        });

        binding.editReviewScreen.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {

                Intent intent = new Intent(Review_Activity.this, Create_Trip_Activity.class);
                startActivity(intent);

            }
        });

        binding.backIcon.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {

                Intent intent = new Intent(Review_Activity.this, New_Trip_Activity.class);
                startActivity(intent);

            }
        });
    }
}