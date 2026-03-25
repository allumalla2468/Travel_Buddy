package com.example.travel.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.Toast;

import com.example.travel.R;
import com.example.travel.databinding.ActivityCreateTripBinding;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Create_Trip_Activity extends AppCompatActivity {

    ActivityCreateTripBinding binding;
    private Switch privacySwitch;

    private Calendar startDateCalendar;
    private Calendar endDateCalendar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCreateTripBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        privacySwitch = findViewById(R.id.privacySwitch); // Initialize the Switch

        startDateCalendar = Calendar.getInstance();
        endDateCalendar = Calendar.getInstance();

        // Remove onClickListeners for start_date and end_date EditTexts
        binding.startDate.setInputType(InputType.TYPE_NULL);
        binding.endDate.setInputType(InputType.TYPE_NULL);

        // Set onClickListener for start_calendar_icon ImageView
        ImageView startCalendarIcon = findViewById(R.id.start_calendar_icon);
        startCalendarIcon.setOnClickListener(v -> showDatePickerDialog(binding.startDate, true));

        // Set onClickListener for end_calendar_icon ImageView
        ImageView endCalendarIcon = findViewById(R.id.end_calendar_icon);
        endCalendarIcon.setOnClickListener(v -> showDatePickerDialog(binding.endDate, false));


        binding.backIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Create_Trip_Activity.this, Dashboard_Activity.class);
                startActivity(intent);
            }
        });


        binding.plushIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (binding.deviationLayout.getVisibility() == View.GONE) {
                    binding.deviationLayout.setVisibility(View.VISIBLE);
                    binding.plushIcon.setImageResource(R.drawable.minus_icon);

//                    setImageViewSize(plush_icon, 20, 20);

                } else {
                    binding.deviationLayout.setVisibility(View.GONE);
                    binding.plushIcon.setImageResource(R.drawable.plus_icon);
                }
            }
        });


        binding.createANewTripButton.setOnClickListener(v -> createTrip());

        // Set up the privacy switch listener
        privacySwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                showToast("Details can be seen by everybody.");
            } else {
                showToast("Details can be seen by me.");
            }
        });

    }

    private void showDatePickerDialog(final View view, boolean isStartDate) {
        final Calendar calendar = Calendar.getInstance();
        final DatePickerDialog.OnDateSetListener dateSetListener = (view1, year, monthOfYear, dayOfMonth) -> {
            calendar.set(Calendar.YEAR, year);
            calendar.set(Calendar.MONTH, monthOfYear);
            calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            if (view instanceof TextInputEditText) {
                TextInputEditText editText = (TextInputEditText) view;
                editText.setText(dateFormat.format(calendar.getTime()));
            }
        };

        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        int style = AlertDialog.THEME_HOLO_LIGHT;

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this, style, dateSetListener, year, month, day
        );

        // Set date constraints
        if (isStartDate) {
            // For start date, limit to today or earlier
            datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
        } else {
            // For end date, limit to today or later
            Calendar today = Calendar.getInstance();
            today.add(Calendar.DAY_OF_YEAR, 1); // to avoid setting minDate to the current date which might be causing the issue
            datePickerDialog.getDatePicker().setMinDate(today.getTimeInMillis());
        }

        datePickerDialog.show();

    }

    public void createTrip() {
        String tripName = binding.title.getText().toString().trim();
        String origin = binding.origin.getText().toString().trim();
        String deviation = binding.deviation.getText().toString().trim();
        String destination = binding.destination.getText().toString().trim();
        String startDate = binding.startDate.getText().toString().trim();
        String endDate = binding.endDate.getText().toString().trim();
        String description = binding.description.getText().toString().trim();

        if (validateInputs(tripName, origin, destination, startDate, endDate)) {
            Intent intent = new Intent(Create_Trip_Activity.this, New_Trip_Activity.class);
            intent.putExtra("tripName", tripName);
            intent.putExtra("origin", origin);
            intent.putExtra("deviation", deviation);
            intent.putExtra("destination", destination);
            intent.putExtra("startDate", startDate);
            intent.putExtra("endDate", endDate);
            intent.putExtra("description", description);
            startActivity(intent);
        }
    }


    private boolean validateInputs(String tripName, String origin, String destination, String startDate, String endDate) {
        if (tripName.isEmpty()) {
            showToast("Please enter a trip name.");
            return false;
        }
        if (origin.isEmpty()) {
            showToast("Please enter the origin.");
            return false;
        }
        if (destination.isEmpty()) {
            showToast("Please enter the destination.");
            return false;
        }
        if (startDate.isEmpty()) {
            showToast("Please enter the start date.");
            return false;
        }
        if (endDate.isEmpty()) {
            showToast("Please enter the end date.");
            return false;
        }

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        try {
            Date start = dateFormat.parse(startDate);
            Date end = dateFormat.parse(endDate);
            if (start.after(end)) {
                showToast("End date must be after start date.");
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            showToast("Invalid date format.");
            return false;
        }

        return true;
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
