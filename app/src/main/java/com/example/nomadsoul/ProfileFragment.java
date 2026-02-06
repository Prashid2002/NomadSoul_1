package com.example.nomadsoul;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import de.hdodenhof.circleimageview.CircleImageView;

public class ProfileFragment extends Fragment {

    // Views
    private ImageView ivBack, ivEditProfile;
    private CircleImageView ivProfileImage;
    private TextView tvProfileName, tvProfileSubtitle, tvPhone, tvEmail;
    private TextView tvWalletAmount, tvTripsCount;
    private TextView tvWishlist, tvPayment, tvInvite, tvOffers, tvSettings, tvLogout;

    // Firebase
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        // Initialize Firebase
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Initialize Views
        initializeViews(view);

        // Load User Data
        loadUserProfile();

        // Set Click Listeners
        setClickListeners();

        return view;
    }

    private void initializeViews(View view) {
        ivBack = view.findViewById(R.id.ivBack);
        ivEditProfile = view.findViewById(R.id.ivEditProfile);
        ivProfileImage = view.findViewById(R.id.ivProfileImage);
        tvProfileName = view.findViewById(R.id.tvProfileName);
        tvProfileSubtitle = view.findViewById(R.id.tvProfileSubtitle);
        tvPhone = view.findViewById(R.id.tvPhone);
        tvEmail = view.findViewById(R.id.tvEmail);
        tvWalletAmount = view.findViewById(R.id.tvWalletAmount);
        tvTripsCount = view.findViewById(R.id.tvTripsCount);
        tvWishlist = view.findViewById(R.id.tvWishlist);
        tvPayment = view.findViewById(R.id.tvPayment);
        tvInvite = view.findViewById(R.id.tvInvite);
        tvOffers = view.findViewById(R.id.tvOffers);
        tvSettings = view.findViewById(R.id.tvSettings);
        tvLogout = view.findViewById(R.id.tvLogout);
    }

    private void loadUserProfile() {
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser != null) {
            tvEmail.setText(currentUser.getEmail());

            // Fetch additional user data from Firestore
            db.collection("users").document(currentUser.getUid()).get()
                    .addOnCompleteListener(task -> {
                        // FRAGMENT LIFECYCLE CHECK
                        // Ensure the fragment is still attached to an activity before doing any UI work.
                        if (!isAdded() || getContext() == null) {
                            return; // Exit if the fragment is detached.
                        }

                        if (task.isSuccessful()) {
                            DocumentSnapshot document = task.getResult();
                            if (document.exists()) {
                                tvProfileName.setText(document.getString("fullName"));
                                tvPhone.setText(document.getString("phoneNumber"));

                                // Load profile image
                                String profileImageUrl = document.getString("profileImageUrl");
                                if (profileImageUrl != null && !profileImageUrl.isEmpty()) {
                                    Glide.with(getContext()).load(profileImageUrl).into(ivProfileImage);
                                }
                            }
                        } else {
                            Toast.makeText(getContext(), "Failed to load profile data.", Toast.LENGTH_SHORT).show();
                        }
                    });
        }
    }

    private void setClickListeners() {
        ivBack.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().onBackPressed();
            }
        });

        ivEditProfile.setOnClickListener(v -> Toast.makeText(getContext(), "Edit Profile Clicked", Toast.LENGTH_SHORT).show());
        tvWishlist.setOnClickListener(v -> Toast.makeText(getContext(), "Wishlist Clicked", Toast.LENGTH_SHORT).show());
        tvPayment.setOnClickListener(v -> Toast.makeText(getContext(), "Payment Methods Clicked", Toast.LENGTH_SHORT).show());
        tvInvite.setOnClickListener(v -> Toast.makeText(getContext(), "Invite Friends Clicked", Toast.LENGTH_SHORT).show());
        tvOffers.setOnClickListener(v -> Toast.makeText(getContext(), "Offers Clicked", Toast.LENGTH_SHORT).show());
        tvSettings.setOnClickListener(v -> Toast.makeText(getContext(), "Settings Clicked", Toast.LENGTH_SHORT).show());

        tvLogout.setOnClickListener(v -> {
            mAuth.signOut();
            Intent intent = new Intent(getContext(), LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}
