package com.example.vendordashboard;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView; // Import TextView for the upload boxes
import android.widget.Toast; // Import Toast for feedback

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;

public class Step_4_Fragment extends Fragment {

    // 1. Declare the listener interface
    private OnboardingFragmentInteractionListener listener;

    // --- View Variables ---
    private MaterialButton submitButton;
    private ImageView backArrow;
    private TextView uploadFrontBox;
    private TextView uploadBackBox;

    // --- State Tracking ---
    private boolean hasUploadedFront = false;
    private boolean hasUploadedBack = false;

    // 2. Get the listener from the host Activity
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
        // Inflate the layout for this fragment
        // Make sure your XML file is named fragment_step_4_.xml
        return inflater.inflate(R.layout.fragment_step_4_, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Find the views for this fragment
        submitButton = view.findViewById(R.id.btn_submit);
        backArrow = view.findViewById(R.id.iv_back_arrow);
        uploadFrontBox = view.findViewById(R.id.tv_upload_front); // <-- Find upload box 1
        uploadBackBox = view.findViewById(R.id.tv_upload_back);   // <-- Find upload box 2

        // Set the "Submit" button listener
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Validation is handled by the button's enabled state
                if (listener != null) {
                    listener.goToNextPage();
                }
            }
        });

        // Set the "Back" button listener
        backArrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.goToPreviousPage();
                }
            }
        });

        // --- Add Listeners for Upload Boxes ---

        uploadFrontBox.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: Launch image picker for Front Side

                // --- Simulate a successful upload ---
                Toast.makeText(getContext(), "Front side selected!", Toast.LENGTH_SHORT).show();
                uploadFrontBox.setText("id_front.jpg"); // Give user feedback
                hasUploadedFront = true;
                updateButtonState(); // Check if the button can be enabled
            }
        });

        uploadBackBox.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: Launch image picker for Back Side

                // --- Simulate a successful upload ---
                Toast.makeText(getContext(), "Back side selected!", Toast.LENGTH_SHORT).show();
                uploadBackBox.setText("id_back.jpg"); // Give user feedback
                hasUploadedBack = true;
                updateButtonState(); // Check if the button can be enabled
            }
        });

        // Set the initial button state (it will be disabled)
        updateButtonState();
    }

    /**
     * Helper method to check if all conditions are met to enable the submit button.
     */
    private void updateButtonState() {
        // Enable the submit button ONLY if both files are "uploaded"
        submitButton.setEnabled(hasUploadedFront && hasUploadedBack);
    }

    // 5. Clean up the listener
    @Override
    public void onDetach() {
        super.onDetach();
        listener = null;
    }
}