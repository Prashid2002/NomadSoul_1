package com.example.nomadsoul;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.nomadsoul.Adapter.AdventureAdapter;
import com.example.nomadsoul.Adapter.CategoryAdapter;
import com.example.nomadsoul.Adapter.HomestayAdapter;
import com.example.nomadsoul.Modal.AdventureModel;
import com.example.nomadsoul.Modal.CategoryModel;
import com.example.nomadsoul.Modal.HomestayModel;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.ArrayList;

public class HomeFragment extends Fragment implements CategoryAdapter.OnCategoryClickListener {

    private RecyclerView rvCategories, rvFeatured, rvHomestays;
    private CategoryAdapter categoryAdapter;
    private AdventureAdapter adventureAdapter;
    private HomestayAdapter homestayAdapter;
    private TextView txtGreeting;

    private ArrayList<CategoryModel> categoryList;
    private ArrayList<AdventureModel> adventureList;
    private ArrayList<HomestayModel> homestayList;

    private FirebaseAuth mAuth;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        mAuth = FirebaseAuth.getInstance();

        rvCategories = view.findViewById(R.id.rvCategories);
        rvFeatured = view.findViewById(R.id.rvFeatured);
        rvHomestays = view.findViewById(R.id.rvHomestays);
        txtGreeting = view.findViewById(R.id.txtGreeting);

        updateGreeting();
        setupCategoryRecycler();
        setupAdventureRecycler();
        setupHomestayRecycler();

        return view;
    }

    private void updateGreeting() {
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser != null) {
            String displayName = currentUser.getDisplayName();
            if (displayName != null && !displayName.isEmpty()) {
                txtGreeting.setText("Hello, " + displayName + " 👋");
            } else {
                txtGreeting.setText("Hello, " + currentUser.getEmail() + " 👋");
            }
        }
    }

    private void setupCategoryRecycler() {
        categoryList = new ArrayList<>();
        categoryList.add(new CategoryModel("Trekking"));
        categoryList.add(new CategoryModel("Kayaking"));
        categoryList.add(new CategoryModel("Safari"));
        categoryList.add(new CategoryModel("Cycling"));
        categoryList.add(new CategoryModel("Paragliding"));

        categoryAdapter = new CategoryAdapter(getContext(), categoryList, this);
        rvCategories.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rvCategories.setAdapter(categoryAdapter);
    }

    private void setupAdventureRecycler() {
        adventureList = new ArrayList<>();
        adventureList.add(new AdventureModel("Mountain Trek", "Manali", "₹1999", R.drawable.a_1));
        adventureList.add(new AdventureModel("River Rafting", "Rishikesh", "₹2499", R.drawable.a2));
        adventureList.add(new AdventureModel("Desert Safari", "Jaisalmer", "₹2999", R.drawable.a_1));

        adventureAdapter = new AdventureAdapter(adventureList, getContext());
        rvFeatured.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rvFeatured.setAdapter(adventureAdapter);
    }

    private void setupHomestayRecycler() {
        homestayList = new ArrayList<>();
        homestayList.add(new HomestayModel("Cozy Mountain Stay", "4.8", "₹1499/night", R.drawable.homestay_img_1));
        homestayList.add(new HomestayModel("Lakeside Cottage", "4.6", "₹1299/night", R.drawable.a_1));
        homestayList.add(new HomestayModel("Forest Retreat", "4.9", "₹1799/night", R.drawable.a2));

        homestayAdapter = new HomestayAdapter(homestayList, getContext());
        rvHomestays.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
        rvHomestays.setAdapter(homestayAdapter);
    }

    // ✅ Handle category click events
    @Override
    public void onCategoryClick(String categoryName) {
        Toast.makeText(getContext(), "Selected: " + categoryName, Toast.LENGTH_SHORT).show();

        // 🔥 You can filter data here dynamically
        // Example: Filter adventureList based on categoryName
    }
}
