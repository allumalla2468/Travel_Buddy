package com.example.travel.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatEditText;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.travel.R;
import com.example.travel.database.DatabaseHelper;
import com.example.travel.database.SharedPrefsHelper;
import com.example.travel.databinding.ActivityLoginBinding;

public class Login_Activity extends AppCompatActivity {

    ActivityLoginBinding binding;
    private DatabaseHelper databaseHelper;
    private boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        databaseHelper = new DatabaseHelper(this);

        binding.signupTxt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Login_Activity.this, Signup_Activity.class);
                startActivity(intent);
            }
        });

//        binding.signinButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                String username = binding.emailId.getText().toString().trim();
//                String password = binding.password.getText().toString().trim();
//
//                if (username.isEmpty() || password.isEmpty()) {
//                    Toast.makeText(Login_Activity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
//                } else {
//                    boolean isUserExist = databaseHelper.checkUser(username, password);
//                    if (isUserExist) {
//                        int userId = databaseHelper.getUserIdByUsername(username);
//                        SharedPrefsHelper.getInstance(Login_Activity.this).saveUserId(userId);
//
//                        Toast.makeText(Login_Activity.this, "Login Successful", Toast.LENGTH_SHORT).show();
//                        Intent intent = new Intent(Login_Activity.this, Dashboard_Activity.class);
//                        startActivity(intent);
//                    } else {
//                        Toast.makeText(Login_Activity.this, "Invalid Credentials", Toast.LENGTH_SHORT).show();
//                    }
//                }
//            }
//        });

        binding.signinButton.setOnClickListener(v -> {
            String username = binding.emailId.getText().toString().trim();
            String password = binding.password.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(Login_Activity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                boolean isUserExist = databaseHelper.checkUser(username, password);
                if (isUserExist) {
                    int userId = databaseHelper.getUserIdByUsername(username);
                    SharedPrefsHelper.getInstance(Login_Activity.this).saveUserId(userId);

                    Toast.makeText(Login_Activity.this, "Login Successful", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(Login_Activity.this, Dashboard_Activity.class);
                    startActivity(intent);
                } else {
                    Toast.makeText(Login_Activity.this, "Invalid Credentials", Toast.LENGTH_SHORT).show();
                }
            }

        });

        // Password visibility toggle
        binding.passwordToggle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (isPasswordVisible) {
                    binding.password.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                    binding.passwordToggle.setImageResource(R.drawable.ic_baseline_visibility_off_24);
                } else {
                    binding.password.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                    binding.passwordToggle.setImageResource(R.drawable.ic_baseline_visibility_24);
                }
                isPasswordVisible = !isPasswordVisible;
                binding.password.setSelection(binding.password.length());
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
