package com.example.nomadsoul.Adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.nomadsoul.onboardingFragment_1;
import com.example.nomadsoul.onboardingFragment_2;
import com.example.nomadsoul.onboardingFragment_3;

public class onboardingAdapter extends FragmentStateAdapter {

    public onboardingAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 1:
                return new onboardingFragment_2();
            case 2:
                return new onboardingFragment_3();
            default:
                return new onboardingFragment_1();
        }
    }

    @Override
    public int getItemCount() {
        return 3; // Total number of onboarding screens
    }
}
