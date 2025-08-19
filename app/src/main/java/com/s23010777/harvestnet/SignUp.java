package com.s23010777.harvestnet;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// This activity handles user registration (sign-up) with input fields for username, password, and business name.
public class SignUp extends AppCompatActivity {

    // UI components
    EditText editUsername, editPassword, editBusinessName;
    Button btnSignUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_up);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.sign_up_layout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        DatabaseHelper db = new DatabaseHelper(this);

        // Link UI elements with their XML IDs
        editUsername = findViewById(R.id.editUsername);
        editPassword = findViewById(R.id.editPassword);
        editBusinessName = findViewById(R.id.editBusinessName);
        btnSignUp = findViewById(R.id.btnSignUp);

        // Handle Sign Up button click
        btnSignUp.setOnClickListener(v -> {
            String username = editUsername.getText().toString().trim();
            String password = editPassword.getText().toString().trim();
            String businessName = editBusinessName.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty() || businessName.isEmpty()) {
                Toast.makeText(SignUp.this, "All fields must be filled", Toast.LENGTH_SHORT).show();
            } else if (password.length() < 6 || !password.matches(".*[A-Za-z].*") || !password.matches(".*\\d.*")) {
                Toast.makeText(SignUp.this, "Password must be at least 6 characters and contain a letter and a number", Toast.LENGTH_SHORT).show();
            } else if (db.isUsernameTaken(username)) {
                Toast.makeText(SignUp.this, "Username already taken", Toast.LENGTH_SHORT).show();
            } else {
                boolean inserted = db.insertUser(username, password, businessName);
                if (inserted) {
                    Toast.makeText(SignUp.this, "Account created. Please log in.", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(SignUp.this, MainActivity.class));
                    finish();
                } else {
                    Toast.makeText(SignUp.this, "Error creating account", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}