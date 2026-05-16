package com.example.phoebe;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        EditText emailInput = findViewById(R.id.etForgotEmail);
        Button resetBtn = findViewById(R.id.btnResetPassword);
        TextView backToLogin = findViewById(R.id.tvBackToLogin);

        resetBtn.setOnClickListener(v -> {
            String email = emailInput.getText().toString().trim();

            if (email.isEmpty()) {
                emailInput.setError("Email is required");
            } else {
                // Here you would typically call your Firebase or API reset method
                Toast.makeText(ForgotPasswordActivity.this,
                        "Reset link sent to: " + email, Toast.LENGTH_LONG).show();
            }
        });

        backToLogin.setOnClickListener(v -> {
            // Closes this activity and returns to the previous one (Login)
            finish();
        });
    }
}