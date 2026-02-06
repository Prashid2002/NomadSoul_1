package com.example.vendordashboard;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.util.ArrayList;
import java.util.List;

public class ManageListingFragment extends Fragment {

    // Views
    private RecyclerView rvListings;
    private ListingAdapter adapter;
    private List<Listing> listingList;
    private Button btnProperties, btnActivities;
    private TextView tvTotalListings, tvActiveListings;
    private FloatingActionButton fabAdd;

    // Firebase
    private FirebaseFirestore db;
    private FirebaseAuth mAuth;
    private String currentUserId;

    // State
    private String currentType = "properties"; // Default

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_manage_listing, container, false);

        // 1. Init Views
        initViews(view);

        // 2. Init Firebase
        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        if (mAuth.getCurrentUser() != null) {
            currentUserId = mAuth.getCurrentUser().getUid();
        } else {
            Toast.makeText(getContext(), "Please Login First", Toast.LENGTH_SHORT).show();
            return view;
        }

        // 3. Setup RecyclerView
        rvListings.setLayoutManager(new LinearLayoutManager(getContext()));
        listingList = new ArrayList<>();
        adapter = new ListingAdapter(listingList, getContext());
        rvListings.setAdapter(adapter);

        // 4. Setup Listeners
        setupListeners();

        // 5. Initial Load (Properties)
        fetchData("properties");

        return view;
    }

    private void initViews(View view) {
        rvListings = view.findViewById(R.id.rvListings);
        btnProperties = view.findViewById(R.id.btnProperties);
        btnActivities = view.findViewById(R.id.btnActivities);
        tvTotalListings = view.findViewById(R.id.tvTotalListings);
        tvActiveListings = view.findViewById(R.id.tvActiveListings);
        fabAdd = view.findViewById(R.id.fabAdd);
    }

    private void setupListeners() {
        // Toggle: Properties
        btnProperties.setOnClickListener(v -> {
            if (!currentType.equals("properties")) {
                currentType = "properties";
                toggleButtons(true);
                fetchData("properties");
            }
        });

        // Toggle: Activities
        btnActivities.setOnClickListener(v -> {
            if (!currentType.equals("activities")) {
                currentType = "activities";
                toggleButtons(false);
                fetchData("activities");
            }
        });

        // Add Button
        fabAdd.setOnClickListener(v -> showAddSelectionDialog());
    }

    private void toggleButtons(boolean isPropertiesSelected) {
        if (isPropertiesSelected) {
            // Highlight Properties
            btnProperties.setBackgroundResource(R.drawable.toggle_button_selected);
            btnProperties.setTextColor(ContextCompat.getColor(requireContext(), R.color.black)); // Or white if your drawable is dark

            // Dim Activities
            btnActivities.setBackgroundResource(R.drawable.toggle_button_unselected);
            btnActivities.setTextColor(ContextCompat.getColor(requireContext(), R.color.black));
        } else {
            // Highlight Activities
            btnActivities.setBackgroundResource(R.drawable.toggle_button_selected);
            btnActivities.setTextColor(ContextCompat.getColor(requireContext(), R.color.black));

            // Dim Properties
            btnProperties.setBackgroundResource(R.drawable.toggle_button_unselected);
            btnProperties.setTextColor(ContextCompat.getColor(requireContext(), R.color.black));
        }
    }

    private void fetchData(String collectionName) {

        db.collection(collectionName)
                .whereEqualTo("vendorId", currentUserId)
                // .whereEqualTo("verificationStatus", "APPROVED")  <-- REMOVE THIS LINE
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    listingList.clear();

                    if (!queryDocumentSnapshots.isEmpty()) {
                        for (DocumentSnapshot doc : queryDocumentSnapshots) {
                            String id = doc.getId();

                            // Safe Title
                            String title = doc.contains("title") ? doc.getString("title") : doc.getString("propertyName");

                            // Safe Location
                            String location = doc.getString("location");

                            // Safe Price
                            double price = 0.0;
                            Object priceObj = doc.get("price");
                            if (priceObj instanceof Number) {
                                price = ((Number) priceObj).doubleValue();
                            } else if (priceObj instanceof String) {
                                try {
                                    price = Double.parseDouble((String) priceObj);
                                } catch (NumberFormatException e) { price = 0.0; }
                            }

                            // Get Status (PENDING, APPROVED, REJECTED)
                            String status = doc.getString("verificationStatus");

                            // Safe Image
                            List<String> images = (List<String>) doc.get("imageUrls");
                            if (images == null) images = new ArrayList<>();

                            listingList.add(new Listing(id, title, location, status, price, images, collectionName));
                        }
                    }

                    // Update UI Counts
                    tvTotalListings.setText(String.valueOf(listingList.size()));

                    // Optional: Calculate Active (Approved) listings separately for the other counter
                    long activeCount = listingList.stream().filter(l -> "APPROVED".equals(l.getStatus())).count();
                    tvActiveListings.setText(String.valueOf(activeCount));

                    adapter.notifyDataSetChanged();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(getContext(), "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    Log.e("FetchError", e.getMessage());
                });
    }    private void showAddSelectionDialog() {
        final CharSequence[] options = {"Add New Property", "Add New Activity", "Cancel"};
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("What would you like to add?");
        builder.setItems(options, (dialog, item) -> {
            if (options[item].equals("Add New Property")) {
                startActivity(new Intent(getActivity(), AddListingActivity.class));
            } else if (options[item].equals("Add New Activity")) {
                startActivity(new Intent(getActivity(), AddNewActivity.class));
            } else {
                dialog.dismiss();
            }
        });
        builder.show();
    }
}