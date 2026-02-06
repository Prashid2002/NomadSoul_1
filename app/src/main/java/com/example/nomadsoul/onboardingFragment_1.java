package com.example.nomadsoul;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

public class onboardingFragment_1 extends Fragment {

    Button btnContinue;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout
        View view = inflater.inflate(R.layout.fragment_onboarding_1, container, false);

        // Initialize button
        btnContinue = view.findViewById(R.id.btnContinue);

        // Set click listener
        btnContinue.setOnClickListener(v -> {
            if (getActivity() instanceof onboardingActivity) {
                ((onboardingActivity) getActivity()).nextPage();  // Call method to go to next fragment
            }
        });

        return view;
    }
}
