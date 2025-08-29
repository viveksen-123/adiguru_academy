package com.example.adiguruacademy;

import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.adiguruacademy.databinding.ActivityRegistrationBinding;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import java.util.HashMap;

public class RegistrationActivity extends AppCompatActivity {

    private ActivityRegistrationBinding binding;
    private Uri selectedImageUri;
    private DatabaseReference databaseReference;
    private StorageReference storageReference;
    private ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityRegistrationBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Initialize Firebase references
        databaseReference = FirebaseDatabase.getInstance().getReference("users");
        storageReference = FirebaseStorage.getInstance().getReference("profileImages");
        progressDialog = new ProgressDialog(this);

        // Open image picker when user clicks on the profile image view
        binding.profileImageView.setOnClickListener(v -> {
            // Open image picker
            Intent intent = new Intent(Intent.ACTION_PICK);
            intent.setType("image/*");
            startActivityForResult(intent, 100);
        });

        // Handle form submission
        binding.submitButton.setOnClickListener(v -> {
            // Validate the form fields
            if (selectedImageUri == null) {
                Toast.makeText(this, "Select a profile image", Toast.LENGTH_SHORT).show();
                return;
            }
            if (binding.fullNameEditText.getText().toString().isEmpty()) {
                Toast.makeText(this, "Full Name is required", Toast.LENGTH_SHORT).show();
                return;
            }
            if (binding.fatherNameEditText.getText().toString().isEmpty()) {
                Toast.makeText(this, "Father Name is required", Toast.LENGTH_SHORT).show();
                return;
            }
            if (binding.phoneEditText.getText().toString().isEmpty()) {
                Toast.makeText(this, "Phone Number is required", Toast.LENGTH_SHORT).show();
                return;
            }
            if (binding.emailEditText.getText().toString().isEmpty()) {
                Toast.makeText(this, "Email ID is required", Toast.LENGTH_SHORT).show();
                return;
            }
            if (binding.addressEditText.getText().toString().isEmpty()) {
                Toast.makeText(this, "Address is required", Toast.LENGTH_SHORT).show();
                return;
            }
            // Proceed with uploading data to Firebase
            uploadDataToFirebase();
        });
    }

    private void uploadDataToFirebase() {
        progressDialog.setMessage("Uploading...");
        progressDialog.show();

        // Generate unique user ID
        String userId = databaseReference.push().getKey(); // unique ID
        if (userId == null) {
            progressDialog.dismiss();
            Toast.makeText(this, "Error generating user ID", Toast.LENGTH_SHORT).show();
            return;
        }

        // Firebase Storage reference for the image
        StorageReference fileRef = storageReference.child(userId + ".jpg");

        // Upload image to Firebase Storage
        fileRef.putFile(selectedImageUri)
                .addOnSuccessListener(taskSnapshot -> fileRef.getDownloadUrl()
                        .addOnSuccessListener(uri -> {
                            // Create user data map
                            HashMap<String, String> userMap = new HashMap<>();
                            userMap.put("username", binding.fullNameEditText.getText().toString());
                            userMap.put("fatherName", binding.fatherNameEditText.getText().toString());
                            userMap.put("dob", binding.phoneEditText.getText().toString()); // Assuming phone as D.O.B for now
                            userMap.put("email", binding.emailEditText.getText().toString());
                            userMap.put("phone", binding.phoneEditText.getText().toString());
                            userMap.put("address", binding.addressEditText.getText().toString());
                            userMap.put("profileImageUrl", uri.toString());

                            // Save user data in Firebase Realtime Database
                            databaseReference.child(userId).setValue(userMap)
                                    .addOnSuccessListener(aVoid -> {
                                        progressDialog.dismiss();
                                        Toast.makeText(this, "Registration Successful!", Toast.LENGTH_SHORT).show();
                                        startActivity(new Intent(this, LoginActivity.class));
                                        finish();
                                    })
                                    .addOnFailureListener(e -> {
                                        progressDialog.dismiss();
                                        Log.e("RegistrationActivity", "Registration failed", e);
                                        Toast.makeText(this, "Failed to register!", Toast.LENGTH_SHORT).show();
                                    });
                        }))
                .addOnFailureListener(e -> {
                    progressDialog.dismiss();
                    Log.e("RegistrationActivity", "Image upload failed", e);
                    Toast.makeText(this, "Image upload failed!", Toast.LENGTH_SHORT).show();
                });
    }

    // Handle the result of the image picker
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 100 && resultCode == RESULT_OK && data != null) {
            selectedImageUri = data.getData();
            binding.profileImageView.setImageURI(selectedImageUri);
            Log.d("RegistrationActivity", "Selected image URI: " + selectedImageUri.toString());
        } else {
            Log.d("RegistrationActivity", "Image picking failed or canceled");
        }
    }
}
