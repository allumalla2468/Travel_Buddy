package com.example.travel.activity;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.travel.R;
import com.example.travel.database.DatabaseHelper;
import com.example.travel.databinding.ActivityPreviewBinding;
import com.example.travel.model.Trip;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

public class Preview_Activity extends AppCompatActivity {

    private static final int REQUEST_IMAGE_PICKER = 1001;
    private static final int REQUEST_IMAGE_CAPTURE = 1002;
    private static final int PERMISSION_REQUEST_CODE = 1003;

    ActivityPreviewBinding binding;

    private RecyclerView recyclerView;
    private ImageAdapter imageAdapter;
    private DatabaseHelper databaseHelper;
    private Trip trip;
    private ArrayList<Bitmap> images;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPreviewBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        recyclerView = findViewById(R.id.recycler_view_images);
        databaseHelper = new DatabaseHelper(this);
        checkAndRequestPermissions();

        binding.backIcon.setOnClickListener(view -> {
            Intent intent = new Intent(Preview_Activity.this, Dashboard_Activity.class);
            startActivity(intent);
        });

        binding.editPreviewScreen.setOnClickListener(view -> {
            showImageSourceDialog();
        });

        // Set up RecyclerView with GridLayoutManager
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3)); // 3 columns in the grid
        recyclerView.setHasFixedSize(true);

        // Retrieve the trip data from the Intent
        trip = (Trip) getIntent().getSerializableExtra("trip");

        if (trip != null) {
            binding.textViewTitle.setText(trip.getTripName());
            binding.textViewSubtitle.setText(trip.getOrigin());
            binding.textViewDescription.setText(trip.getDescription());
            binding.date.setText(trip.getStartDate());

            images = databaseHelper.getTripImages(trip.getTripId());

            // Set up adapter with images
            imageAdapter = new ImageAdapter(images);
            recyclerView.setAdapter(imageAdapter);
        }
    }

    private void showImageSourceDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Image Source")
                .setItems(new String[]{"Camera", "Gallery"}, (dialog, which) -> {
                    switch (which) {
                        case 0:
                            openCamera();
                            break;
                        case 1:
                            openGallery();
                            break;
                    }
                })
                .show();
    }

    private boolean checkAndRequestPermissions() {
        ArrayList<String> listPermissionsNeeded = new ArrayList<>();
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            listPermissionsNeeded.add(Manifest.permission.CAMERA);
        }
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            listPermissionsNeeded.add(Manifest.permission.WRITE_EXTERNAL_STORAGE);
        }
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            listPermissionsNeeded.add(Manifest.permission.READ_EXTERNAL_STORAGE);
        }
        if (!listPermissionsNeeded.isEmpty()) {
            ActivityCompat.requestPermissions(this, listPermissionsNeeded.toArray(new String[0]), PERMISSION_REQUEST_CODE);
            return false;
        }
        return true;
    }

    private void openCamera() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
        }
    }

    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, REQUEST_IMAGE_PICKER);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            if (requestCode == REQUEST_IMAGE_PICKER && data != null) {
                try {
                    Uri selectedImageUri = data.getData();
                    InputStream inputStream = getContentResolver().openInputStream(selectedImageUri);
                    Bitmap originalBitmap = BitmapFactory.decodeStream(inputStream);

                    // Resize the bitmap
                    Bitmap resizedBitmap = resizeBitmap(originalBitmap, 800, 800);

                    // Add the image to the database with JPEG compression
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    resizedBitmap.compress(Bitmap.CompressFormat.JPEG, 20, byteArrayOutputStream);
                    byte[] imageData = byteArrayOutputStream.toByteArray();

                    boolean isImageAdded = databaseHelper.addImageToTrip(trip.getTripId(), imageData);

                    if (isImageAdded) {
                        images.add(resizedBitmap);
                        imageAdapter.notifyDataSetChanged();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else if (requestCode == REQUEST_IMAGE_CAPTURE && data != null) {
                try {
                    Bitmap originalBitmap = (Bitmap) data.getExtras().get("data");

                    // Resize the bitmap
                    Bitmap resizedBitmap = resizeBitmap(originalBitmap, 800, 800);

                    // Add the image to the database with JPEG compression
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    resizedBitmap.compress(Bitmap.CompressFormat.JPEG, 20, byteArrayOutputStream);
                    byte[] imageData = byteArrayOutputStream.toByteArray();

                    boolean isImageAdded = databaseHelper.addImageToTrip(trip.getTripId(), imageData);

                    if (isImageAdded) {
                        images.add(resizedBitmap);
                        imageAdapter.notifyDataSetChanged();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openCamera();
            }
        }
    }

    // Helper method to resize the bitmap
    private Bitmap resizeBitmap(Bitmap originalBitmap, int width, int height) {
        int originalWidth = originalBitmap.getWidth();
        int originalHeight = originalBitmap.getHeight();

        float scaleFactor = Math.min(((float) width / originalWidth), ((float) height / originalHeight));
        int scaledWidth = Math.round(originalWidth * scaleFactor);
        int scaledHeight = Math.round(originalHeight * scaleFactor);

        return Bitmap.createScaledBitmap(originalBitmap, scaledWidth, scaledHeight, true);
    }

    // Adapter for RecyclerView
    private class ImageAdapter extends RecyclerView.Adapter<ImageAdapter.ImageViewHolder> {

        private ArrayList<Bitmap> images;

        ImageAdapter(ArrayList<Bitmap> images) {
            this.images = images;
        }

        @Override
        public ImageViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_image, parent, false);
            return new ImageViewHolder(view);
        }

        @Override
        public void onBindViewHolder(ImageViewHolder holder, int position) {
            Bitmap image = images.get(position);
            Glide.with(Preview_Activity.this).load(image).into(holder.imageView);
        }

        @Override
        public int getItemCount() {
            return images.size();
        }

        // ViewHolder class
        class ImageViewHolder extends RecyclerView.ViewHolder {
            ImageView imageView;

            ImageViewHolder(View itemView) {
                super(itemView);
                imageView = itemView.findViewById(R.id.imageView);

            }
        }
    }
}
