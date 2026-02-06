package com.example.vendordashboard;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.appbar.MaterialToolbar;

public class AddListingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_listing);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        if (savedInstanceState == null) {
            // Load the initial fragment without adding to back stack
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new AddListingStep1Fragment())
                    .commit();
        }
    }

    /**
     * Navigates to the given fragment, replacing the current one and adding the transaction to the back stack.
     * @param fragment The fragment to navigate to.
     */
    public void navigateTo(Fragment fragment) {
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fm.beginTransaction();
        fragmentTransaction.replace(R.id.fragment_container, fragment);
        fragmentTransaction.addToBackStack(null); // This allows the user to press back to return to the previous step.
        fragmentTransaction.commit();
    }
}
