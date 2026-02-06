package com.example.nomadsoul;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils; // ✨ Import TextUtils for validation
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast; // ✨ Import Toast for messages

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull; // ✨ Import NonNull
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

// ✨ Import Firebase Auth
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputEditText; // ✨ Import EditText

public class LoginActivity extends AppCompatActivity {

    // ✨ Declare all UI elements and Firebase Auth
    private TextInputEditText emailTxt, passwordTxt;
    private Button loginBtn;
    private TextView signupText;
    private LinearLayout loginCard;
    private FirebaseAuth mAuth; // ✨ Firebase Auth instance

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // ✨ Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // ✨ Check if user is already logged in
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser != null && currentUser.isEmailVerified()) {
            // User is signed in and verified, redirect to HomeActivity
            Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
            startActivity(intent);
            finish(); // Finish LoginActivity to prevent going back
            return; // ✨ Skip the rest of onCreate
        }

        // ✨ Find all views, including new EditTexts
        emailTxt = findViewById(R.id.emailLoginTxt);
        passwordTxt = findViewById(R.id.passwordLoginTxt);
        loginBtn = findViewById(R.id.loginButton);
        signupText = findViewById(R.id.signupText);
        loginCard = findViewById(R.id.loginCard);

        // --- Signup Text Click (Your existing correct code) ---
        signupText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loginCard.setVisibility(View.GONE);
                loadFragment(new RegisterFragment());
            }
        });

        // --- Login Button Click (Updated with Firebase) ---
        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // ✨ Call the new login method
                loginUser();
            }
        });

        // --- Back Stack Listener (Your existing correct code) ---
        getSupportFragmentManager().addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() {
            @Override
            public void onBackStackChanged() {
                if (getSupportFragmentManager().getBackStackEntryCount() == 0) {
                    loginCard.setVisibility(View.VISIBLE);
                }
            }
        });
    }

    // ✨ This is the new method to handle user login
    private void loginUser() {
        String email = emailTxt.getText().toString().trim();
        String password = passwordTxt.getText().toString().trim();

        // --- 1. Validation ---
        if (TextUtils.isEmpty(email)) {
            emailTxt.setError("Email is required.");
            return;
        }
        if (TextUtils.isEmpty(password)) {
            passwordTxt.setError("Password is required.");
            return;
        }

        // --- 2. Firebase Sign-In ---
        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            FirebaseUser user = mAuth.getCurrentUser();
                            if (user != null && user.isEmailVerified()) {
                                // Sign in success
                                Toast.makeText(LoginActivity.this, "Login Successful!", Toast.LENGTH_SHORT).show();

                                // Navigate to HomeActivity
                                Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
                                // Clear the activity stack
                                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                startActivity(intent);
                                finish(); // Finish LoginActivity so user can't go back
                            } else {
                                // Email not verified
                                Toast.makeText(LoginActivity.this, "Please verify your email address.", Toast.LENGTH_LONG).show();
                                FirebaseAuth.getInstance().signOut(); // Sign out user
                            }

                        } else {
                            // If sign in fails, display a message to the user.
                            Toast.makeText(LoginActivity.this, "Authentication Failed: " + task.getException().getMessage(),
                                    Toast.LENGTH_LONG).show();
                        }
                    }
                });
    }

    // --- Load Fragment Method (Your existing correct code) ---
    private void loadFragment(Fragment fragment) {
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fm.beginTransaction();
        fragmentTransaction.replace(R.id.fragment_container, fragment);
        fragmentTransaction.addToBackStack(null);
        fragmentTransaction.commit();
    }
}