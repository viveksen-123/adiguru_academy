package com.example.adiguruacademy.ui.gallery;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.adiguruacademy.databinding.FragmentGalleryBinding;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class GalleryFragment extends Fragment {

    private FragmentGalleryBinding binding;
    private DatabaseReference databaseReference;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentGalleryBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        databaseReference = FirebaseDatabase.getInstance().getReference("users");

        // For simplicity, fetch any one user (later you can fetch based on logged-in user ID)
        databaseReference.limitToFirst(1).get().addOnSuccessListener(snapshot -> {
            if (snapshot.exists()) {
                for (DataSnapshot childSnapshot : snapshot.getChildren()) {
                    String username = childSnapshot.child("username").getValue(String.class);
                    String fatherName = childSnapshot.child("fatherName").getValue(String.class);
                    String dob = childSnapshot.child("dob").getValue(String.class);
                    String email = childSnapshot.child("email").getValue(String.class);
                    String phone = childSnapshot.child("phone").getValue(String.class);
                    String address = childSnapshot.child("address").getValue(String.class);
                    String profileImageUrl = childSnapshot.child("profileImageUrl").getValue(String.class);

                    binding.textUsername.setText("Full Name: " + username);
                    binding.textFatherName.setText("Father Name: " + fatherName);
                    binding.textDob.setText("D.O.B: " + dob);
                    binding.textEmail.setText("Email: " + email);
                    binding.textPhone.setText("Phone: " + phone);
                    binding.textAddress.setText("Address: " + address);

                    loadImage(profileImageUrl);
                }
            } else {
                Toast.makeText(getContext(), "No user found", Toast.LENGTH_SHORT).show();
            }
        }).addOnFailureListener(error -> Toast.makeText(getContext(), "Error loading data", Toast.LENGTH_SHORT).show());

        return root;
    }

    private void loadImage(String url) {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.execute(() -> {
            try {
                URL imageUrl = new URL(url);
                HttpURLConnection connection = (HttpURLConnection) imageUrl.openConnection();
                connection.getInputStream();
                connection.connect();
                InputStream input = connection.getInputStream();
                Bitmap bitmap = BitmapFactory.decodeStream(input);
                requireActivity().runOnUiThread(() -> binding.profileImageView.setImageBitmap(bitmap));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
