package com.example.vendordashboard;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

import com.google.firebase.auth.FirebaseAuth;

// Implement the listener interface
public class LoginActivity extends AppCompatActivity implements OnboardingFragmentInteractionListener {

    private EditText emailEditText;
    private EditText passwordEditText;
    private Button loginButton;
    private TextView signupText;
    private FirebaseAuth mAuth;
    private View loginCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        mAuth = FirebaseAuth.getInstance();

        emailEditText = findViewById(R.id.emailLoginTxt);
        passwordEditText = findViewById(R.id.passwordLoginTxt);
        loginButton = findViewById(R.id.loginButton);
        signupText = findViewById(R.id.signupText);
        loginCard = findViewById(R.id.loginCard);

        loginButton.setOnClickListener(v -> loginUser());

        signupText.setOnClickListener(v -> {
            // Hide the login card and load the registration fragment
            loginCard.setVisibility(View.GONE);
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new Step_2_Fragment())
                    .addToBackStack(null)
                    .commit();
        });
    }

    private void loginUser() {
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        if (TextUtils.isEmpty(email)) {
            Toast.makeText(getApplicationContext(), "Enter email address!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            Toast.makeText(getApplicationContext(), "Enter password!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Authenticate user
        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(LoginActivity.this, task -> {
                    if (task.isSuccessful()) {
                        // Sign in success, navigate to the DashboardActivity
                        Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intent);
                        finish();
                    } else {
                        // If sign in fails, display a message to the user.
                        Toast.makeText(LoginActivity.this, "Authentication failed: " + task.getException().getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }

    @Override
    public void onBackPressed() {
        FragmentManager fragmentManager = getSupportFragmentManager();
        if (fragmentManager.getBackStackEntryCount() > 0) {
            fragmentManager.popBackStack();
            loginCard.setVisibility(View.VISIBLE);
        } else {
            super.onBackPressed();
        }
    }

    // --- Implementation of OnboardingFragmentInteractionListener ---

    @Override
    public void goToNextPage() {
        // Not needed in this context, but must be implemented
    }

    @Override
    public void goToPreviousPage() {
        // This is handled by onBackPressed()
        onBackPressed();
    }

    @Override
    public void skipToPage(int pageIndex) {
        // Not needed in this context
    }

    @Override
    public void completeOnboarding() {
        // This will be called from Step_2_Fragment after successful registration
        Intent intent = new Intent(this, DashboardActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}
