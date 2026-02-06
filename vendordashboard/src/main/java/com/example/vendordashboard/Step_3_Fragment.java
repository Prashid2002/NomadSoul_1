package com.example.vendordashboard;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class Step_3_Fragment extends Fragment {

    private static final String TAG = "Step_3_Fragment";

    private OnboardingFragmentInteractionListener listener;
    private TextInputEditText etBusinessName;
    private RadioGroup rgOfferType;
    private AutoCompleteTextView activeCountry;

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnboardingFragmentInteractionListener) {
            listener = (OnboardingFragmentInteractionListener) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must implement OnboardingFragmentInteractionListener");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_step_3_, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Initialize Firebase
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Initialize views
        etBusinessName = view.findViewById(R.id.et_business_name);
        rgOfferType = view.findViewById(R.id.rg_offer_type);
        activeCountry = view.findViewById(R.id.active_country);
        MaterialButton btnNext = view.findViewById(R.id.btn_next);
        ImageView backArrow = view.findViewById(R.id.iv_back_arrow);

        setupCountryDropdown();

        btnNext.setOnClickListener(v -> saveBusinessDetails());

        backArrow.setOnClickListener(v -> {
            if (listener != null) {
                listener.goToPreviousPage();
            }
        });
    }

    private void setupCountryDropdown() {
        // Note: You need to create a `countries_array` in your strings.xml or a new arrays.xml
        String[] countries = {"India", "USA", "UK", "Canada", "Australia"}; // Example array
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_dropdown_item_1line,
                countries
        );
        activeCountry.setAdapter(adapter);
        activeCountry.setOnClickListener(v -> activeCountry.showDropDown());
    }

    private void saveBusinessDetails() {
        if (!validateInput()) {
            return;
        }

        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser == null) {
            Toast.makeText(getContext(), "User not logged in. Please go back.", Toast.LENGTH_SHORT).show();
            return;
        }

        String userId = currentUser.getUid();
        String businessName = etBusinessName.getText().toString().trim();
        String country = activeCountry.getText().toString().trim();

        int selectedId = rgOfferType.getCheckedRadioButtonId();
        RadioButton selectedRadioButton = getView().findViewById(selectedId);
        String offerType = selectedRadioButton.getText().toString();

        // Create a data map
        Map<String, Object> vendorDetails = new HashMap<>();
        vendorDetails.put("businessName", businessName.isEmpty() ? "N/A" : businessName);
        vendorDetails.put("offerType", offerType);
        vendorDetails.put("countryOfOperation", country);
        vendorDetails.put("uid", userId);

        // Save to Firestore
        db.collection("vendors").document(userId).set(vendorDetails)
                .addOnSuccessListener(aVoid -> {
                    Log.d(TAG, "Vendor details successfully written!");
                    if (listener != null) {
                        listener.goToNextPage();
                    }
                })
                .addOnFailureListener(e -> {
                    Log.w(TAG, "Error writing vendor details", e);
                    Toast.makeText(getContext(), "Error saving details: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    private boolean validateInput() {
        if (rgOfferType.getCheckedRadioButtonId() == -1) {
            Toast.makeText(getContext(), "Please select what you offer.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (activeCountry.getText().toString().trim().isEmpty()) {
            Toast.makeText(getContext(), "Please select a country.", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    @Override
    public void onDetach() {
        super.onDetach();
        listener = null;
    }
}
