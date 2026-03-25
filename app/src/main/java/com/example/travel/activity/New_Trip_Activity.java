package com.example.travel.activity;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.travel.R;
import com.example.travel.database.DatabaseHelper;
import com.example.travel.database.SharedPrefsHelper;
import com.example.travel.databinding.ActivityNewTripBinding;
import com.google.android.material.textfield.TextInputEditText;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

public class New_Trip_Activity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;

    ActivityNewTripBinding binding;

    private ArrayList<Bitmap> imageBitmaps = new ArrayList<>();
    private static final int REQUEST_IMAGE_CAPTURE = 1;
    private String tripName, origin, deviation, destination, startDate, endDate, description;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityNewTripBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        databaseHelper = new DatabaseHelper(this);

        // Retrieve the trip details passed from Create_Trip_Activity
        Intent intent = getIntent();
        tripName = intent.getStringExtra("tripName");
        origin = intent.getStringExtra("origin");
        deviation = intent.getStringExtra("deviation");
        destination = intent.getStringExtra("destination");
        startDate = intent.getStringExtra("startDate");
        endDate = intent.getStringExtra("endDate");
        description = intent.getStringExtra("description");

        binding.textViewSubtitle.setText(tripName);
        binding.textViewDescription.setText(description);
        binding.startName.setText(origin);
        binding.endName.setText(destination);
        binding.startDate.setText(startDate);
        binding.endDate.setText(endDate);

        binding.captureImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dispatchTakePictureIntent();
            }
        });

        binding.editNewScreen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent1 = new Intent(New_Trip_Activity.this, Create_Trip_Activity.class);
                startActivity(intent1);
            }
        });

        binding.backIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent1 = new Intent(New_Trip_Activity.this, Create_Trip_Activity.class);
                startActivity(intent1);
            }
        });

        findViewById(R.id.add_review).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addTrip();
            }
        });
    }

    private void dispatchTakePictureIntent() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_IMAGE_CAPTURE && resultCode == RESULT_OK) {
            Bundle extras = data.getExtras();
            Bitmap imageBitmap = (Bitmap) extras.get("data");
            if (imageBitmap != null) {
                imageBitmaps.add(imageBitmap);
                Toast.makeText(this, "Image added successfully", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void addTrip() {
        String review = binding.reviewTitle.getText().toString().trim();
        String feel = binding.whatDoYouFeel.getText().toString().trim();

        ArrayList<byte[]> photosByteArrayList = new ArrayList<>();
        for (Bitmap bitmap : imageBitmaps) {
            photosByteArrayList.add(convertBitmapToByteArray(bitmap));
        }

        int userId = SharedPrefsHelper.getInstance(this).getUserId();
        boolean isInserted = databaseHelper.addTrip(userId, tripName, origin, deviation, destination, startDate, endDate, description, review, feel, photosByteArrayList);

        if (isInserted) {
            Toast.makeText(this, "Trip added successfully", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(New_Trip_Activity.this, Review_Activity.class);
            intent.putExtra("tripName", getIntent().getStringExtra("tripName"));
            intent.putExtra("origin", getIntent().getStringExtra("origin"));
            intent.putExtra("deviation", getIntent().getStringExtra("deviation"));
            intent.putExtra("destination", getIntent().getStringExtra("destination"));
            intent.putExtra("startDate", getIntent().getStringExtra("startDate"));
            intent.putExtra("endDate", getIntent().getStringExtra("endDate"));
            intent.putExtra("description", getIntent().getStringExtra("description"));

            startActivity(intent);
        } else {
            Toast.makeText(this, "Failed to add trip", Toast.LENGTH_SHORT).show();
        }
    }

    private byte[] convertBitmapToByteArray(Bitmap bitmap) {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 20, stream);
        return stream.toByteArray();
    }
}