package com.example.vendordashboard;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback; // <-- Import this
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.example.vendordashboard.Adaptor.OnboardingAdapter;
import com.google.firebase.FirebaseApp;

// Implement the listener interface
public class OnboardingActivity extends AppCompatActivity implements OnboardingFragmentInteractionListener {

    private ViewPager2 viewPager;
    private FragmentStateAdapter pagerAdapter;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_onboarding);

        // Initialize Firebase
        FirebaseApp.initializeApp(this);

        // Find the ViewPager2 and instantiate the adapter
        viewPager = findViewById(R.id.view_pager);
        pagerAdapter = new OnboardingAdapter(this);
        viewPager.setAdapter(pagerAdapter);

        // Disable user swiping
        viewPager.setUserInputEnabled(false);

        // Your existing EdgeToEdge code
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // --- THIS IS THE CO RRECTED BACK NAVIGATION ---
        // Add the OnBackPressedCallback
        OnBackPressedCallback callback = new OnBackPressedCallback(true /* enabled by default */) {
            @Override
            public void handleOnBackPressed() {
                // Handle the back button event
                int currentItem = viewPager.getCurrentItem();
                if (currentItem > 0) {
                    // If not on the first page, go to the previous page
                    viewPager.setCurrentItem(currentItem - 1);
                } else {
                    // If on the first page, allow the system to handle
                    // the back button (which will exit the activity).
                    // We must disable this callback first to prevent an infinite loop.
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        };
        getOnBackPressedDispatcher().addCallback(this, callback);
        // --- END OF CORRECTION ---
    }

    // --- Implement the Interface Methods ---

    @Override
    public void goToNextPage() {
        int currentItem = viewPager.getCurrentItem();
        if (currentItem < pagerAdapter.getItemCount() - 1) {
            viewPager.setCurrentItem(currentItem + 1);
        }
    }

    @Override
    public void goToPreviousPage() {
        // This method is now simplified. It's only called by fragment back arrows.
        // The system back gesture is handled by OnBackPressedCallback.
        int currentItem = viewPager.getCurrentItem();
        if (currentItem > 0) {
            viewPager.setCurrentItem(currentItem - 1);
        }
    }

    @Override
    public void skipToPage(int pageIndex) {
        // Used for the "Skip" button
        if (pageIndex >= 0 && pageIndex < pagerAdapter.getItemCount()) {
            viewPager.setCurrentItem(pageIndex);
        }
    }

    @Override
    public void completeOnboarding() {
        // Create an Intent to launch DashboardActivity
        Intent intent = new Intent(this, DashboardActivity.class);

        // Start the new activity
        startActivity(intent);

        // Finish this OnboardingActivity so the user can't go back to it
        finish();
    }

    //
    // --- NO LONGER OVERRIDING onBackPressed() ---
    //
}