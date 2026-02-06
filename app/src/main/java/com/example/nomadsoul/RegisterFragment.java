package com.example.nomadsoul;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast; // ✨ Import Toast for showing messages
import android.text.TextUtils; // ✨ Import TextUtils for validation

// ✨ Import Firebase Auth classes
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseUser; // ✨ Import FirebaseUser
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import androidx.annotation.NonNull;

// ✨ Import EditTexts
import com.google.android.material.textfield.TextInputEditText;

public class RegisterFragment extends Fragment {

    // ✨ Declare Firebase Auth instance
    private FirebaseAuth mAuth;

    // ✨ Declare UI components
    private TextInputEditText emailTxt, passwordTxt, cPasswordTxt;
    private Button registerBtn;
    private TextView loginText;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_register, container, false);

        // ✨ Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // ✨ Find all your views
        emailTxt = view.findViewById(R.id.emailTxt);
        passwordTxt = view.findViewById(R.id.passwordTxt);
        cPasswordTxt = view.findViewById(R.id.cPasswordTxt);
        registerBtn = view.findViewById(R.id.registerButton);
        loginText = view.findViewById(R.id.loginText);

        // --- Register Button Click ---
        registerBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // ✨ Call the new registration method
                registerNewUser();
            }
        });

        // --- Login Text Click (Corrected) ---
        loginText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Just pop the back stack to return to the login view
                if (getActivity() != null) {
                    getActivity().getSupportFragmentManager().popBackStack();
                }
            }
        });

        return view;
    }

    // ✨ This is the new method to handle registration
    private void registerNewUser() {
        String email, password, confirmPassword;
        email = emailTxt.getText().toString().trim();
        password = passwordTxt.getText().toString().trim();
        confirmPassword = cPasswordTxt.getText().toString().trim();

        // --- 1. Validation ---
        if (TextUtils.isEmpty(email)) {
            emailTxt.setError("Email is required.");
            return;
        }
        if (TextUtils.isEmpty(password)) {
            passwordTxt.setError("Password is required.");
            return;
        }
        if (password.length() < 6) {
            passwordTxt.setError("Password must be at least 6 characters.");
            return;
        }
        if (!password.equals(confirmPassword)) {
            cPasswordTxt.setError("Passwords do not match.");
            return;
        }

        // --- 2. Firebase User Creation ---
        // This method creates the user in the Firebase backend
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            // User registration successful, now send verification email
                            FirebaseUser user = mAuth.getCurrentUser();
                            if (user != null) {
                                user.sendEmailVerification()
                                        .addOnCompleteListener(new OnCompleteListener<Void>() {
                                            @Override
                                            public void onComplete(@NonNull Task<Void> task) {
                                                if (task.isSuccessful()) {
                                                    Toast.makeText(getActivity(), "Registration successful. Please check your email for verification.", Toast.LENGTH_LONG).show();
                                                    // Sign out the user to force login after verification
                                                    FirebaseAuth.getInstance().signOut();
                                                    // Go back to login screen
                                                    if (getActivity() != null) {
                                                        getActivity().getSupportFragmentManager().popBackStack();
                                                    }
                                                } else {
                                                    Toast.makeText(getActivity(), "Failed to send verification email.", Toast.LENGTH_SHORT).show();
                                                }
                                            }
                                        });
                            }

                        } else {
                            // Registration failed
                            // Common errors: email already in use, weak password
                            Toast.makeText(getActivity(), "Registration Failed: " + task.getException().getMessage(),
                                    Toast.LENGTH_LONG).show();
                        }
                    }
                });
    }
}