package com.example.vendordashboard;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

public class ProfileFragment extends Fragment {

    private TextView tvVendorName, tvVendorLocation;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        tvVendorName = view.findViewById(R.id.tv_vendor_name);
        tvVendorLocation = view.findViewById(R.id.tv_vendor_location);

        loadVendorProfile();

        Button btnLogout = view.findViewById(R.id.btn_logout);
        btnLogout.setOnClickListener(v -> {
            // Sign out from Firebase
            FirebaseAuth.getInstance().signOut();

            // Create an intent to go to the LoginActivity
            Intent intent = new Intent(getActivity(), LoginActivity.class);

            // Clear the back stack and start a new task
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(intent);

            // Finish the current activity (DashboardActivity)
            if (getActivity() != null) {
                getActivity().finish();
            }
        });

        return view;
    }

    private void loadVendorProfile() {
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser != null) {
            String uid = currentUser.getUid();
            DocumentReference userRef = db.collection("vendors").document(uid);

            userRef.get().addOnSuccessListener(documentSnapshot -> {
                if (documentSnapshot.exists()) {
                    String fullName = documentSnapshot.getString("fullName");
                    String location = documentSnapshot.getString("location");

                    if (fullName != null && !fullName.isEmpty()) {
                        tvVendorName.setText(fullName);
                    } else {
                        tvVendorName.setText("Vendor Name");
                    }

                    if (location != null && !location.isEmpty()) {
                        tvVendorLocation.setText(location);
                    } else {
                        tvVendorLocation.setText("Location not set");
                    }

                } else {
                    tvVendorName.setText("Vendor Name");
                    tvVendorLocation.setText("Location not set");
                }
            }).addOnFailureListener(e -> {
                tvVendorName.setText("Error loading name");
                tvVendorLocation.setText("Error loading location");
            });
        }
    }
}
