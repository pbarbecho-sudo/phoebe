package com.example.phoebe; // Replace with your actual package name

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    // Declare UI elements
    private ImageView profileIcon;
    private EditText etEmail, etPassword;
    private TextView tvForgotPassword, tvSignUp;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Make sure this matches your XML file name (e.g., activity_login.xml)
        setContentView(R.layout.activity_login);

        // Initialize views by linking them to the XML IDs
        initViews();

        // Set up click listeners for user interactions
        setupClickListeners();
    }

    private void initViews() {
        profileIcon = findViewById(R.id.profileIcon);
        btnLogin = findViewById(R.id.btnLogin);

        // Note: Added IDs here for Java mapping. See the XML checklist below.
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);
        tvSignUp = findViewById(R.id.tvSignUp);
    }

    private void setupClickListeners() {
        // Handle Login Button Click
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleLogin();
            }
        });

        // Handle Forgot Password Click
        tvForgotPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(LoginActivity.this, "Forgot Password Clicked", Toast.LENGTH_SHORT).show();
                // TODO: Open ForgotPasswordActivity here
            }
        });

        // Handle Sign Up Click
        tvSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(LoginActivity.this, "Navigate to Sign Up", Toast.LENGTH_SHORT).show();
                // TODO: Open SignUpActivity here
            }
        });
    }

    private void handleLogin() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Basic Validation
        if (email.isEmpty()) {
            etEmail.setError("Email is required");
            etEmail.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            etPassword.setError("Password is required");
            etPassword.requestFocus();
            return;
        }

        // Processing Login (Placeholder logic)
        Toast.makeText(this, "Logging in: " + email, Toast.LENGTH_SHORT).show();
        // TODO: Add your backend authentication logic here
    }
}