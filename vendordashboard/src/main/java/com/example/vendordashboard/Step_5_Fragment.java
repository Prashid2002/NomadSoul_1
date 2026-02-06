package com.example.vendordashboard;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView; // Import TextView for the upload box
import android.widget.Toast; // Import Toast for feedback

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;

public class Step_5_Fragment extends Fragment {

    private OnboardingFragmentInteractionListener listener;

    // --- View Variables ---
    private MaterialButton submitButton;
    private MaterialButton skipButton;
    private ImageView backArrow;
    private TextView uploadBox;

    // Track if a file has been "uploaded" to enable the submit button
    private boolean hasUploadedFile = false;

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
        return inflater.inflate(R.layout.fragment_step_5_, container, false);
        // The comment here should match this file name
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // --- Find all the views by their correct IDs ---
        submitButton = view.findViewById(R.id.btn_submit);
        skipButton = view.findViewById(R.id.btn_skip); // <-- Fixed: Find the skip button
        backArrow = view.findViewById(R.id.iv_back_arrow);
        uploadBox = view.findViewById(R.id.tv_upload_box); // <-- Fixed: Find the upload box

        // --- Set Listeners ---

        // Set the "Submit" button listener
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // This check is good, but the button will only be enabled if a file is uploaded
                if (listener != null) {
                    listener.goToNextPage();
                }
            }
        });

        // Set the "Skip" button listener
        skipButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    // This tells the Activity to go to the 6th fragment (index 5)
                    listener.skipToPage(5); // <-- Fixed: Added skip logic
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

        // Set the "Upload" box listener
        uploadBox.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // --- This is where you would launch your file picker intent ---
                // For now, we'll just simulate a file being selected

                Toast.makeText(getContext(), "File selected!", Toast.LENGTH_SHORT).show();
                hasUploadedFile = true;

                // Give visual feedback to the user
                uploadBox.setText("business_license.pdf");

                // Update the button state
                updateButtonState();
            }
        });

        // Set the initial state of the button
        updateButtonState();
    }

    // --- Helper Method ---

    /**
     * Enables or disables the submit button based on validation logic.
     */
    private void updateButtonState() {
        // Fixed: Enable the submit button ONLY if a file has been "uploaded"
        submitButton.setEnabled(hasUploadedFile);
    }

    @Override
    public void onDetach() {
        super.onDetach();
        listener = null;
    }
}