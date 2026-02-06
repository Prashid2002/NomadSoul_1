package com.example.vendordashboard;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.android.material.button.MaterialButton; // <-- Import this

public class Step_7_Fragment extends Fragment {

    // 1. Declare the listener interface
    private OnboardingFragmentInteractionListener listener;

    // 2. Get the listener from the host Activity
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnboardingFragmentInteractionListener) {
            listener = (OnboardingFragmentInteractionListener) context;
        } else {
            // Throw an error if the Activity doesn't implement the interface
            throw new RuntimeException(context.toString()
                    + " must implement OnboardingFragmentInteractionListener");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_step_7_, container, false);
    }

    // 3. Find views and set click listeners after the view is created
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Find the button by its ID from your XML
        MaterialButton goToDashboardButton = view.findViewById(R.id.btn_go_to_dashboard);

        // Set the click listener
        goToDashboardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 4. Call the 'completeOnboarding' method, not 'goToNextPage'
                if (listener != null) {
                    listener.completeOnboarding(); // <-- THIS IS THE FIX
                }
            }
        });
    }

    // 5. Clean up the listener on detach to prevent memory leaks
    @Override
    public void onDetach() {
        super.onDetach();
        listener = null;
    }
}

