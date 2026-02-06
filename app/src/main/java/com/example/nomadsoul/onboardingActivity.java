package com.example.nomadsoul;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.example.nomadsoul.Adapter.onboardingAdapter;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class onboardingActivity extends AppCompatActivity {

    private static final String TAG = "onboardingActivity";
    private ViewPager2 viewPager;
    private onboardingAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        viewPager = findViewById(R.id.viewPager);
        adapter = new onboardingAdapter(this);
        viewPager.setAdapter(adapter);

        TabLayout tabIndicator = findViewById(R.id.tabIndicator);
        new TabLayoutMediator(tabIndicator, viewPager, (tab, position) -> {}).attach();

        // Optional: observe page changes for debug
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override public void onPageSelected(int position) {
                super.onPageSelected(position);
                Log.d(TAG, "Page selected: " + position);
            }
        });
    }

    public void nextPage() {
        int current = viewPager.getCurrentItem();
        int lastIndex = adapter.getItemCount() - 1;
        Log.d(TAG, "nextPage() called. current=" + current + " lastIndex=" + lastIndex);

        if (current < lastIndex) {
            viewPager.setCurrentItem(current + 1, true);
            Log.d(TAG, "Moved to page: " + (current + 1));
        } else {
            // last page -> start main
            startActivity(new Intent(onboardingActivity.this, LoginActivity.class));
            finish();
        }
    }
}
