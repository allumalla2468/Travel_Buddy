//package com.example.travel.activity;
//
//import androidx.annotation.Nullable;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.core.app.ActivityCompat;
//import androidx.core.content.ContextCompat;
//
//import android.Manifest;
//import android.app.AlertDialog;
//import android.content.DialogInterface;
//import android.content.Intent;
//import android.content.pm.PackageManager;
//import android.graphics.Bitmap;
//import android.net.Uri;
//import android.os.Bundle;
//import android.provider.MediaStore;
//import android.view.View;
//import android.widget.ImageView;
//import android.widget.TextView;
//import android.widget.Toast;
//
//import com.example.travel.R;
//import com.example.travel.database.DatabaseHelper;
//import com.example.travel.database.SharedPrefsHelper;
//import com.google.android.material.textfield.TextInputEditText;
//
//import java.io.ByteArrayOutputStream;
//import java.io.IOException;
//import java.io.InputStream;
//
//public class New_Trip_Activity extends AppCompatActivity {
//
//    private DatabaseHelper databaseHelper;
//    TextInputEditText review_title, what_do_you_feel;
//    TextView textViewSubtitle, textViewDescription, start_name, end_name, start_date, end_date;
//    ImageView capture_img, capture_video;
//    private Bitmap selectedImageBitmap;
//    private Uri selectedVideoUri;
//    private static final int REQUEST_IMAGE_CAPTURE = 1;
//    private static final int REQUEST_VIDEO_CAPTURE = 2;
//    private static final int REQUEST_VIDEO_PICK = 3;
//    private static final int REQUEST_CAMERA_PERMISSION = 100;
//
//    private String tripName, origin, deviation, destination, startDate, endDate, description;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_new_trip);
//
//        review_title = findViewById(R.id.review_title);
//        what_do_you_feel = findViewById(R.id.what_do_you_feel);
//        capture_img = findViewById(R.id.capture_img);
//        capture_video = findViewById(R.id.capture_video);
//
//        textViewSubtitle = findViewById(R.id.textViewSubtitle);
//        textViewDescription = findViewById(R.id.textViewDescription);
//        start_name = findViewById(R.id.start_name);
//        end_name = findViewById(R.id.end_name);
//        start_date = findViewById(R.id.start_date);
//        end_date = findViewById(R.id.end_date);
//
//        databaseHelper = new DatabaseHelper(this);
//
//        // Retrieve the trip details passed from Create_Trip_Activity
//        Intent intent = getIntent();
//        tripName = intent.getStringExtra("tripName");
//        origin = intent.getStringExtra("origin");
//        deviation = intent.getStringExtra("deviation");
//        destination = intent.getStringExtra("destination");
//        startDate = intent.getStringExtra("startDate");
//        endDate = intent.getStringExtra("endDate");
//        description = intent.getStringExtra("description");
//
//        textViewSubtitle.setText(tripName);
//        textViewDescription.setText(description);
//        start_name.setText(origin);
//        end_name.setText(destination);
//        start_date.setText(startDate);
//        end_date.setText(endDate);
//
//        capture_img.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                dispatchTakePictureIntent();
//            }
//        });
//
//        capture_video.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if (ContextCompat.checkSelfPermission(New_Trip_Activity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
//                    ActivityCompat.requestPermissions(New_Trip_Activity.this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
//                } else {
//                    showVideoOptionsDialog();
//                }
//            }
//        });
//
//        findViewById(R.id.add_review).setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                addTrip();
//            }
//        });
//    }
//
//    @Override
//    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
//        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
//        if (requestCode == REQUEST_CAMERA_PERMISSION) {
//            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
//                Toast.makeText(this, "Camera permission granted", Toast.LENGTH_SHORT).show();
//            } else {
//                Toast.makeText(this, "Camera permission denied", Toast.LENGTH_SHORT).show();
//            }
//        }
//    }
//
//    private void dispatchTakePictureIntent() {
//        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
//            startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
//        }
//    }
//
//
//    private void showVideoOptionsDialog() {
//        AlertDialog.Builder builder = new AlertDialog.Builder(this);
//        builder.setTitle("Choose Video")
//                .setItems(new CharSequence[]{"Capture Video", "Select from Gallery"}, new DialogInterface.OnClickListener() {
//                    @Override
//                    public void onClick(DialogInterface dialog, int which) {
//                        if (which == 0) {
//                            dispatchCaptureVideoIntent();
//                        } else {
//                            dispatchSelectVideoIntent();
//                        }
//                    }
//                });
//        builder.create().show();
//    }
//
//
//    private void dispatchCaptureVideoIntent() {
//        Intent takeVideoIntent = new Intent(MediaStore.ACTION_VIDEO_CAPTURE);
//        if (takeVideoIntent.resolveActivity(getPackageManager()) != null) {
//            startActivityForResult(takeVideoIntent, REQUEST_VIDEO_CAPTURE);
//        }
//    }
//
//    private void dispatchSelectVideoIntent() {
//        Intent pickVideoIntent = new Intent(Intent.ACTION_PICK, MediaStore.Video.Media.EXTERNAL_CONTENT_URI);
//        pickVideoIntent.setType("video/*");
//        startActivityForResult(pickVideoIntent, REQUEST_VIDEO_PICK);
//    }
//
//
//    @Override
//    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
//        super.onActivityResult(requestCode, resultCode, data);
//        if (resultCode == RESULT_OK) {
//            if (requestCode == REQUEST_IMAGE_CAPTURE) {
//                Bundle extras = data.getExtras();
//                selectedImageBitmap = (Bitmap) extras.get("data");
//                Toast.makeText(this, "Image added successfully", Toast.LENGTH_SHORT).show();
//            } else if (requestCode == REQUEST_VIDEO_CAPTURE || requestCode == REQUEST_VIDEO_PICK) {
//                selectedVideoUri = data.getData();
//                if (requestCode == REQUEST_VIDEO_CAPTURE) {
//                    Toast.makeText(this, "Video captured successfully", Toast.LENGTH_SHORT).show();
//                } else {
//                    Toast.makeText(this, "Video selected from gallery", Toast.LENGTH_SHORT).show();
//                }
//            }
//        }
//    }
//
//
//
//    private void addTrip() {
//        String review = review_title.getText().toString().trim();
//        String feel = what_do_you_feel.getText().toString().trim();
//
//        byte[] photoByteArray = null;
//        if (selectedImageBitmap != null) {
//            photoByteArray = convertBitmapToByteArray(selectedImageBitmap);
//        }
//        byte[] videoByteArray = null;
//        if (selectedVideoUri != null) {
//            try {
//                videoByteArray = convertUriToByteArray(selectedVideoUri);
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//        }
//
//
//        int userId = SharedPrefsHelper.getInstance(this).getUserId();
//        boolean isInserted = databaseHelper.addTrip(userId, tripName, origin, deviation, destination, startDate, endDate, description, review, feel, photoByteArray, videoByteArray);
//
//        if (isInserted) {
//            Toast.makeText(this, "Trip added successfully", Toast.LENGTH_SHORT).show();
//            Intent intent = new Intent(New_Trip_Activity.this, Review_Activity.class);
//            intent.putExtra("tripName", getIntent().getStringExtra("tripName"));
//            intent.putExtra("origin", getIntent().getStringExtra("origin"));
//            intent.putExtra("deviation", getIntent().getStringExtra("deviation"));
//            intent.putExtra("destination", getIntent().getStringExtra("destination"));
//            intent.putExtra("startDate", getIntent().getStringExtra("startDate"));
//            intent.putExtra("endDate", getIntent().getStringExtra("endDate"));
//            intent.putExtra("description", getIntent().getStringExtra("description"));
//            startActivity(intent);
//        } else {
//            Toast.makeText(this, "Failed to add trip", Toast.LENGTH_SHORT).show();
//        }
//    }
//
//    private byte[] convertBitmapToByteArray(Bitmap bitmap) {
//        ByteArrayOutputStream stream = new ByteArrayOutputStream();
//        bitmap.compress(Bitmap.CompressFormat.PNG, 20, stream);
//        return stream.toByteArray();
//    }
//    private byte[] convertUriToByteArray(Uri uri) throws IOException {
//        ByteArrayOutputStream baos = new ByteArrayOutputStream();
//        InputStream is = getContentResolver().openInputStream(uri);
//        byte[] buffer = new byte[1024];
//        int len;
//        while ((len = is.read(buffer)) != -1) {
//            baos.write(buffer, 0, len);
//        }
//        return baos.toByteArray();
//    }
//}
