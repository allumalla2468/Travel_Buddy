package com.example.travel.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;

import com.example.travel.R;
import com.example.travel.database.DatabaseHelper;
import com.example.travel.databinding.ActivitySignupBinding;

public class Signup_Activity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;

    ActivitySignupBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySignupBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        databaseHelper = new DatabaseHelper(this);


        binding.signinTxt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Signup_Activity.this, Login_Activity.class);
                startActivity(intent);
                finish();
            }
        });



        binding.signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String username = binding.emailId.getText().toString().trim();
                String password = binding.password.getText().toString().trim();
                String phoneNumber = binding.phone.getText().toString().trim();

                if (username.isEmpty() || password.isEmpty() || phoneNumber.isEmpty()) {
                    Toast.makeText(Signup_Activity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {
                    boolean isInserted = databaseHelper.addUser(username, password, phoneNumber);
                    if (isInserted) {
                        Toast.makeText(Signup_Activity.this, "Registration Successful", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(Signup_Activity.this, Login_Activity.class));
                        finish();
                    } else {
                        Toast.makeText(Signup_Activity.this, "Registration Failed", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        // Change status bar color
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = this.getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(getResources().getColor(R.color.purple_800));
        }
    }
}
