package com.example.vendordashboard.Adaptor;


import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.vendordashboard.Step_1_Fragment;
import com.example.vendordashboard.Step_2_Fragment;
import com.example.vendordashboard.Step_3_Fragment;
import com.example.vendordashboard.Step_4_Fragment;
import com.example.vendordashboard.Step_5_Fragment;
import com.example.vendordashboard.Step_6_Fragment;
import com.example.vendordashboard.Step_7_Fragment;

// Make sure you have created these 7 Fragment classes!
// (e.g., WelcomeFragment, CreateAccountFragment, etc.)

public class OnboardingAdapter extends FragmentStateAdapter {

    // Total number of fragments
    private static final int NUM_PAGES = 7;

    public OnboardingAdapter(AppCompatActivity activity) {
        super(activity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // This switch statement returns the correct fragment for each position.
        switch (position) {
            case 0:
                return new Step_1_Fragment(); // Your first screen
            case 1:
                return new Step_2_Fragment(); // Your second screen
            case 2:
                return new Step_3_Fragment(); // ...and so on
            case 3:
                return new Step_4_Fragment();
            case 4:
                return new Step_5_Fragment();
            case 5:
                return new Step_6_Fragment();
            case 6:
                return new Step_7_Fragment();
            default:
                return null;
        }
    }

    @Override
    public int getItemCount() {
        return NUM_PAGES;
    }
}