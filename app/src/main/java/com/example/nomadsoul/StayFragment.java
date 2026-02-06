package com.example.nomadsoul; // Change to your package name

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nomadsoul.Adapter.AllStaysAdapter;
import com.example.nomadsoul.Adapter.TopRatedStayAdapter;
import com.example.nomadsoul.Modal.Stay;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;
import com.google.android.gms.tasks.OnSuccessListener;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class StayFragment extends Fragment { // Or extend AppCompatActivity if it's an Activity

    private static final int LOCATION_PERMISSION_REQUEST_CODE = 101;
    private RecyclerView rvTopRated;
    private RecyclerView rvAllStays;
    private TopRatedStayAdapter topRatedAdapter;
    private AllStaysAdapter allStaysAdapter;
    private List<Stay> topRatedList;
    private List<Stay> allStaysList;
    private FusedLocationProviderClient fusedLocationClient;
    private TextView tvLocation;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the main layout (replace R.layout.your_main_layout_file with the actual name)
        View view = inflater.inflate(R.layout.fragment_stay, container, false);

        // Find RecyclerViews
        rvTopRated = view.findViewById(R.id.rvTopRated);
        rvAllStays = view.findViewById(R.id.rvAllStays);
        tvLocation = view.findViewById(R.id.tvLocation);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(getActivity());

        // Load data in the background
        loadDataInBackground();
        requestLocationPermission();

        return view;
    }

    private void loadDataInBackground() {
        new Thread(() -> {
            // --- Setup Top Rated RecyclerView ---
            topRatedList = new ArrayList<>();
            topRatedList.add(new Stay("Sunderban Hotel and Homesaty", "$150", "https://pix6.agoda.net/hotelImages/36838135/0/605d0a2651299a9a9583aeb0a4bc45cb.jpg?ce=0&s=1024x768", 4.9f, 0, "", "", "")); // Added default values
            topRatedList.add(new Stay("Hohoho Homestay", "$120", "https://www.outthere.travel/wp-content/uploads/2015/07/Howies-HomeStay-Chiang-Mai-Thailand_feat.jpg", 4.8f, 0, "", "", "")); // Added default values
            topRatedList.add(new Stay("Bhoot Bungalow", "$180", "https://cf.bstatic.com/xdata/images/hotel/square600/296415999.webp?k=3613e0832654cba5ea7d5b27edecc3192129474c24dc620322246cd666dc2ab3&o=", 4.7f, 0, "", "", "")); // Added default values

            // --- Setup All Stays RecyclerView ---
            allStaysList = new ArrayList<>();
            allStaysList.add(new Stay("Mountain Hideaway", "$145", "YOUR_IMAGE_URL_1", 4.92f, 128, "Munduk, Bali", "5km away", "Available for your selected date"));
            allStaysList.add(new Stay("City Loft", "$200", "YOUR_IMAGE_URL_2", 4.5f, 95, "Seminyak, Bali", "1km away", "Available next week"));
            allStaysList.add(new Stay("Seaside Cottage", "$130", "YOUR_IMAGE_URL_3", 4.6f, 150, "Canggu, Bali", "Near beach", "Available for your selected date"));
            allStaysList.add(new Stay("Forest Cabin", "$110", "YOUR_IMAGE_URL_4", 4.7f, 75, "Ubud, Bali", "10km away", "Not available"));

            // Update UI on the main thread
            new Handler(Looper.getMainLooper()).post(() -> {
                topRatedAdapter = new TopRatedStayAdapter(getContext(), topRatedList);
                rvTopRated.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
                rvTopRated.setAdapter(topRatedAdapter);

                allStaysAdapter = new AllStaysAdapter(getContext(), allStaysList);
                rvAllStays.setLayoutManager(new LinearLayoutManager(getContext()));
                rvAllStays.setAdapter(allStaysAdapter);
            });
        }).start();
    }

    private void requestLocationPermission() {
        if (ActivityCompat.checkSelfPermission(getContext(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, LOCATION_PERMISSION_REQUEST_CODE);
        } else {
            getCurrentLocation();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                getCurrentLocation();
            } else {
                Toast.makeText(getContext(), "Location permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void getCurrentLocation() {
        if (ActivityCompat.checkSelfPermission(getContext(), Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            fusedLocationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
                    .addOnSuccessListener(getActivity(), new OnSuccessListener<Location>() {
                        @Override
                        public void onSuccess(Location location) {
                            if (location != null) {
                                Geocoder geocoder = new Geocoder(getContext(), Locale.getDefault());
                                try {
                                    List<Address> addresses = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1);
                                    if (addresses != null && !addresses.isEmpty()) {
                                        Address address = addresses.get(0);
                                        String addressLine = address.getLocality() + ", " + address.getCountryCode();
                                        tvLocation.setText(addressLine);
                                    }
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    });
        }
    }
}
