package com.example.vendordashboard;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;
import com.google.firebase.auth.FirebaseUser;
// Step_2_Fragment.java

// Add these imports at the top of your file
import android.content.Intent;
import android.util.Log;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;
import java.security.cert.CertPathValidatorException; // For the trust anchor error

public class Step_2_Fragment extends Fragment {

    private OnboardingFragmentInteractionListener listener;
    private FirebaseAuth mAuth;
    private TextInputEditText etFullName, etEmail, etPassword, etConfirmPassword;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnboardingFragmentInteractionListener) {
            listener = (OnboardingFragmentInteractionListener) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must implement OnboardingFragmentInteractionListener");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        if (getActivity() != null) {
            Window window = getActivity().getWindow();
            window.setStatusBarColor(ContextCompat.getColor(getActivity(), R.color.pGreen));
            window.getDecorView().setSystemUiVisibility(0);
        }
        return inflater.inflate(R.layout.fragment_step_2_, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        mAuth = FirebaseAuth.getInstance();

        etFullName = view.findViewById(R.id.et_full_name);
        etEmail = view.findViewById(R.id.et_email);
        etPassword = view.findViewById(R.id.et_password);
        etConfirmPassword = view.findViewById(R.id.et_confirm_password);
        MaterialButton createAccountButton = view.findViewById(R.id.btn_create_account);
        MaterialButton signInButton = view.findViewById(R.id.btn_sign_in);
        ImageView backArrow = view.findViewById(R.id.iv_back_arrow);

        createAccountButton.setOnClickListener(v -> createAccount());

        signInButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.goToPreviousPage();
            }
        });

        backArrow.setOnClickListener(v -> {
            if (listener != null) {
                listener.goToPreviousPage();
            }
        });
    }



// ... inside your Step_2_Fragment class ...

    private void createAccount() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();
        String fullName = etFullName.getText().toString().trim();

        // --- Your existing validation code is perfect, no changes needed here ---
        if (TextUtils.isEmpty(fullName)) {
            etFullName.setError("Full name is required.");
            return;
        }
        if (TextUtils.isEmpty(email)) {
            etEmail.setError("Email is required.");
            return;
        }
        if (TextUtils.isEmpty(password)) {
            etPassword.setError("Password is required.");
            return;
        }
        if (password.length() < 6) {
            etPassword.setError("Password must be at least 6 characters.");
            return;
        }
        if (!password.equals(confirmPassword)) {
            etConfirmPassword.setError("Passwords do not match.");
            return;
        }

        // --- MODIFIED REGISTRATION LOGIC ---

        // Optional: Show a progress bar here to give user feedback

        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(getActivity(), task -> {
                    // Optional: Hide the progress bar here

                    if (task.isSuccessful()) {
                        // Sign up success!
//                        androidx.camera.camera2.pipe.core.Log.d("Step_2_Fragment", "createUserWithEmail:success");
                        Toast.makeText(getContext(), "Registration successful.", Toast.LENGTH_SHORT).show();

                        // --- START DashboardActivity ---
                        Intent intent = new Intent(getActivity(), DashboardActivity.class);
                        // These flags clear the back stack, so the user can't press "back" to return
                        // to the onboarding/login flow.
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);

                    } else {
                        // Sign up failed. Let's find out why.
//                        androidx.camera.camera2.pipe.core.Log.w("Step_2_Fragment", "createUserWithEmail:failure", task.getException());

                        // Provide specific error messages
                        Exception exception = task.getException();
                        if (exception instanceof FirebaseAuthUserCollisionException) {
                            etEmail.setError("This email address is already in use.");
                            Toast.makeText(getContext(), "This email is already registered.", Toast.LENGTH_SHORT).show();
                        } else if (exception.getCause() instanceof CertPathValidatorException) {
                            // This handles the "Trust anchor not found" error specifically.
                            Toast.makeText(getContext(), "Network Security Error. Check emulator's date & time or your Wi-Fi.", Toast.LENGTH_LONG).show();
                        }
                        else {
                            // For any other errors
                            Toast.makeText(getContext(), "Authentication failed. Please try again.", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
    }

    @Override
    public void onDetach() {
        super.onDetach();
        listener = null;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (getActivity() != null) {
            Window window = getActivity().getWindow();
            window.setStatusBarColor(ContextCompat.getColor(getActivity(), R.color.black));
        }
    }
}
