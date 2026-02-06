package com.example.vendordashboard;

import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback; // Import this
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DashboardActivity extends AppCompatActivity {

    private View dashboardContent;
    private TextView tvWelcome, tvDate;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;
    private BottomNavigationView bottomNavigationView;
    private AppBarLayout appBarLayout;
    private View fragmentContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);

        // 1. Init Firebase
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // 2. Window Styling
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView())
                .setAppearanceLightStatusBars(false);

        // 3. Init Views
        View mainView = findViewById(R.id.main);
        appBarLayout = findViewById(R.id.appBarLayout);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        dashboardContent = findViewById(R.id.dashboard_content);
        fragmentContainer = findViewById(R.id.manageContainer);
        tvWelcome = findViewById(R.id.tvWelcome);
        tvDate = findViewById(R.id.tvDate);
        CardView cardManageListings = findViewById(R.id.cardManageListings);

        // 4. Setup Data
        loadWelcomeMessage();
        setCurrentDate();

        // 5. Handle Window Insets
        ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, 0, systemBars.right, 0);
            appBarLayout.setPadding(0, systemBars.top, 0, 0);
            dashboardContent.setPadding(16, 16, 16, systemBars.bottom);
            fragmentContainer.setPadding(0, 0, 0, systemBars.bottom);
            return insets;
        });

        // 6. Click Listeners
        cardManageListings.setOnClickListener(v -> loadManageListingFragment());
        bottomNavigationView.setOnItemSelectedListener(this::onNavigationItemSelected);

        // --- NEW: BACK PRESS HANDLING ---
        setupBackPressHandler();

        // --- NEW: FRAGMENT STACK LISTENER ---
        // This ensures UI updates correctly whenever the back stack changes (pop or add)
        getSupportFragmentManager().addOnBackStackChangedListener(() -> {
            if (getSupportFragmentManager().getBackStackEntryCount() == 0) {
                // Stack is empty -> We are back at the Dashboard
                dashboardContent.setVisibility(View.VISIBLE);
                appBarLayout.setVisibility(View.VISIBLE);

                // Silently reset Bottom Nav to Dashboard without triggering logic again
                bottomNavigationView.setOnItemSelectedListener(null);
                bottomNavigationView.setSelectedItemId(R.id.nav_dashboard);
                bottomNavigationView.setOnItemSelectedListener(this::onNavigationItemSelected);
            }
        });
    }

    private void setupBackPressHandler() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // If there are fragments in the stack, pop the top one
                if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
                    getSupportFragmentManager().popBackStack();
                } else {
                    // Stack is empty, let the system handle "Back" (usually closes app)
                    setEnabled(false); // Disable this callback
                    getOnBackPressedDispatcher().onBackPressed(); // Call standard back
                }
            }
        });
    }

    private void setCurrentDate() {
        Date currentDate = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("'Today is' MMMM dd, yyyy", Locale.ENGLISH);
        String formattedDate = formatter.format(currentDate);
        tvDate.setText(formattedDate);
    }

    private boolean onNavigationItemSelected(@NonNull MenuItem item) {
        Fragment fragment = null;
        int itemId = item.getItemId();

        appBarLayout.setVisibility(View.VISIBLE);

        if (itemId == R.id.nav_dashboard) {
            getSupportFragmentManager().popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE);
            dashboardContent.setVisibility(View.VISIBLE);
            return true;
        } else if (itemId == R.id.nav_listings) {
            fragment = new ManageListingFragment();
            appBarLayout.setVisibility(View.GONE);
        } else if (itemId == R.id.nav_bookings) {
            // fragment = new BookingsFragment();
        } else if (itemId == R.id.nav_analytics) {
            // fragment = new AnalyticsFragment();
        } else if (itemId == R.id.nav_profile) {
            fragment = new ProfileFragment();
            appBarLayout.setVisibility(View.GONE);
        }

        if (fragment != null) {
            loadFragment(fragment);
            return true;
        }
        return false;
    }

    private void loadFragment(Fragment fragment) {
        dashboardContent.setVisibility(View.GONE);
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.manageContainer, fragment);
        fragmentTransaction.addToBackStack(fragment.getClass().getSimpleName());
        fragmentTransaction.commit();
    }

    private void loadWelcomeMessage() {
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser == null) {
            tvWelcome.setText("Welcome, Vendor!");
            return;
        }

        String uid = currentUser.getUid();
        DocumentReference userRef = db.collection("vendors").document(uid);

        userRef.get().addOnSuccessListener(documentSnapshot -> {
            String welcomeName = null;
            if (documentSnapshot.exists()) {
                welcomeName = documentSnapshot.getString("fullName");
            }
            if (welcomeName == null || welcomeName.isEmpty()) {
                welcomeName = currentUser.getEmail();
            }
            if (welcomeName != null && !welcomeName.isEmpty()) {
                tvWelcome.setText("Welcome, " + welcomeName);
            } else {
                tvWelcome.setText("Welcome, Vendor!");
            }
        }).addOnFailureListener(e -> {
            Log.e("DashboardActivity", "Error fetching vendor details", e);
            tvWelcome.setText("Welcome, Vendor!");
        });
    }

    private void loadManageListingFragment() {
        bottomNavigationView.setSelectedItemId(R.id.nav_listings);
    }

    // --- REMOVED: @Override onBackPressed() is gone. ---
}