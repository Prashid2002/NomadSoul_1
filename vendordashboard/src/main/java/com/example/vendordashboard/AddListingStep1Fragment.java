package com.example.vendordashboard;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class AddListingStep1Fragment extends Fragment {

    // Removed etCategory from here
    private TextInputEditText etTitle, etLocation, etPrice, etDescription;
    private MaterialButton btnNextStep;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_add_listing_step_1, container, false);
    }

    // Inside AddListingStep1Fragment.java

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Notice the IDs match the "et..." IDs from the XML above
        etTitle = view.findViewById(R.id.etPropertyName); // Changed from etTitle
        etLocation = view.findViewById(R.id.etPropertyLocation);
        etPrice = view.findViewById(R.id.etPropertyPrice);
        etDescription = view.findViewById(R.id.etPropertyDescription);

        btnNextStep = view.findViewById(R.id.btnNextStep);

        btnNextStep.setOnClickListener(v -> validateAndProceed());
    }

    private void validateAndProceed() {
        // 2. Validation (Safely check for nulls first)
        if (etTitle == null || isEmpty(etTitle)) {
            Toast.makeText(requireContext(), "Title is required", Toast.LENGTH_SHORT).show();
            return;
        }
        if (etLocation == null || isEmpty(etLocation)) {
            Toast.makeText(requireContext(), "Location is required", Toast.LENGTH_SHORT).show();
            return;
        }
        if (etPrice == null || isEmpty(etPrice)) {
            Toast.makeText(requireContext(), "Price is required", Toast.LENGTH_SHORT).show();
            return;
        }
        if (etDescription == null || isEmpty(etDescription)) {
            Toast.makeText(requireContext(), "Description is required", Toast.LENGTH_SHORT).show();
            return;
        }

        // 3. Create the Data Bundle
        Bundle args = new Bundle();
        args.putString("propertyName", etTitle.getText().toString());
        args.putString("location", etLocation.getText().toString());
        args.putInt("price", Integer.parseInt(etPrice.getText().toString()));
        args.putString("description", etDescription.getText().toString());

        // Pass a default category so Step 5 doesn't break
        args.putString("category", "Standard");

        // 4. Pass to Step 2
        AddListingStep2Fragment step2 = new AddListingStep2Fragment();
        step2.setArguments(args);

        if (getActivity() instanceof AddListingActivity) {
            ((AddListingActivity) getActivity()).navigateTo(step2);
        }
    }

    private boolean isEmpty(TextInputEditText et) {
        return et.getText() == null || et.getText().toString().trim().isEmpty();
    }
}