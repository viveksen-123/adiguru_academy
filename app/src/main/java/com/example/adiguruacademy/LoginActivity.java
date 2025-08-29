package com.example.adiguruacademy;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class LoginActivity extends AppCompatActivity {

    TextInputEditText usernameEditText, passwordEditText;
    Button clearButton, submitButton;
    TextView registerText;

    FirebaseDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        SharedPreferences loginPrefs = getSharedPreferences("loginPrefs", MODE_PRIVATE);
        boolean isLoggedIn = loginPrefs.getBoolean("isLoggedIn", false);
        if (isLoggedIn) {
            startActivity(new Intent(LoginActivity.this, MainActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_login);

        usernameEditText = findViewById(R.id.usernameEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        clearButton = findViewById(R.id.clearButton);
        submitButton = findViewById(R.id.submitButton);
        registerText = findViewById(R.id.registerText);

        database = FirebaseDatabase.getInstance();

        clearButton.setOnClickListener(v -> {
            usernameEditText.setText("");
            passwordEditText.setText("");
        });

        submitButton.setOnClickListener(v -> loginUser());

        registerText.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegistrationActivity.class));
        });
    }

    private void loginUser() {
        String phone = usernameEditText.getText().toString().trim();
        String dob = passwordEditText.getText().toString().trim();

        if (TextUtils.isEmpty(phone)) {
            usernameEditText.setError("Phone Number is required");
            return;
        }

        if (TextUtils.isEmpty(dob)) {
            passwordEditText.setError("Password (D.O.B) is required");
            return;
        }

        database.getReference().child("Users").child(phone)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot snapshot) {
                        if (snapshot.exists()) {
                            String savedDob = snapshot.child("dob").getValue(String.class);

                            if (dob.equals(savedDob)) {
                                SharedPreferences loginPrefs = getSharedPreferences("loginPrefs", MODE_PRIVATE);
                                SharedPreferences.Editor loginEditor = loginPrefs.edit();
                                loginEditor.putBoolean("isLoggedIn", true);
                                loginEditor.apply();

                                Toast.makeText(LoginActivity.this, "Login successful", Toast.LENGTH_SHORT).show();
                                startActivity(new Intent(LoginActivity.this, MainActivity.class));
                                finish();
                            } else {
                                Toast.makeText(LoginActivity.this, "Incorrect Password (D.O.B)", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(LoginActivity.this, "Phone number not registered", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onCancelled(DatabaseError error) {
                        Toast.makeText(LoginActivity.this, "Database Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
