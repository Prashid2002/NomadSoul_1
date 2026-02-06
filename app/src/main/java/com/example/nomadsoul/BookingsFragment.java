package com.example.nomadsoul; // Adjust package name

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat; // Import ContextCompat for colors
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import com.example.nomadsoul.Adapter.BookingsAdapter; // Adjust package name
import com.example.nomadsoul.Modal.Booking;       // Adjust package name

import java.util.ArrayList;
import java.util.List;

public class BookingsFragment extends Fragment {

    private RecyclerView rvBookings;
    private BookingsAdapter bookingsAdapter;
    private List<Booking> upcomingBookings;
    private List<Booking> completedBookings;
    private List<Booking> canceledBookings;

    private Button btnUpcoming, btnCompleted, btnCanceled;
    private FloatingActionButton fabAddBooking;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // ✅ CORRECTED: Inflate the fragment's main layout
        View view = inflater.inflate(R.layout.fragment_bookings, container, false);

        // Find views - this will now work correctly
        rvBookings = view.findViewById(R.id.rvBookings);
        btnUpcoming = view.findViewById(R.id.btnUpcoming);
        btnCompleted = view.findViewById(R.id.btnCompleted);
        btnCanceled = view.findViewById(R.id.btnCanceled);
        fabAddBooking = view.findViewById(R.id.fabAddBooking);

        // Initialize lists (replace with actual data fetching)
        upcomingBookings = new ArrayList<>();
        upcomingBookings.add(new Booking("Mountain Homestay", "Nov 10-12, 2025", "Aspen, Colorado", "$350", "https://img.staticmb.com/mbimages/project/Photo_Gallery/Extra_Large/2021/04/09/IMG_20210409153526.jpg", Booking.BookingType.HOMESTAY));
        upcomingBookings.add(new Booking("River Rafting", "Nov 20, 2025", "10:00 AM", "Zion National Park", "$120", "https://www.tripsavvy.com/thmb/R8x50a_M_lW9M4mQ_h_8w0z1Q5Q=/1500x0/filters:no_upscale():max_bytes(150000):strip_icc()/GettyImages-185933099-598d9e6e0d327a0010996845.jpg", Booking.BookingType.RAFTING));
        upcomingBookings.add(new Booking("Forest Retreat Cabin", "Dec 01-03, 2025", "Great Smoky Mountains", "$400", "https://www.glampinghub.com/blog/wp-content/uploads/2018/12/treehouses-to-stay-in-the-smokeys.jpg", Booking.BookingType.HOMESTAY));


        completedBookings = new ArrayList<>();
        completedBookings.add(new Booking("City Sightseeing Tour", "Oct 05, 2024", "09:00 AM", "New York City", "$80", "https://media.timeout.com/images/105740925/image.jpg", Booking.BookingType.OTHER));

        canceledBookings = new ArrayList<>();
        canceledBookings.add(new Booking("Desert ATV Adventure", "Sep 15, 2024", "Phoenix, Arizona", "$200", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSq7Lh2zQ4c3C3uV4Qx2K0H5rV6R_4_5YgMhw&s", Booking.BookingType.OTHER));


        bookingsAdapter = new BookingsAdapter(getContext(), new ArrayList<>()); // Initialize with empty list
        rvBookings.setLayoutManager(new LinearLayoutManager(getContext()));
        rvBookings.setAdapter(bookingsAdapter);

        // Set initial state
        selectButton(btnUpcoming);
        updateBookingList(upcomingBookings);

        // Set click listeners for the toggle buttons
        btnUpcoming.setOnClickListener(v -> {
            selectButton(btnUpcoming);
            updateBookingList(upcomingBookings);
        });

        btnCompleted.setOnClickListener(v -> {
            selectButton(btnCompleted);
            updateBookingList(completedBookings);
        });

        btnCanceled.setOnClickListener(v -> {
            selectButton(btnCanceled);
            updateBookingList(canceledBookings);
        });

        // FAB click listener (e.g., scroll to top or add new item)
        fabAddBooking.setOnClickListener(v -> {
            // Example: scroll to top
            rvBookings.smoothScrollToPosition(0);
        });

        return view;
    }

    private void selectButton(Button selectedButton) {
        // Use ContextCompat for safer color fetching
        int blackColor = ContextCompat.getColor(requireContext(), R.color.black);
        int whiteColor = ContextCompat.getColor(requireContext(), R.color.white);

        // Reset all buttons
        btnUpcoming.setBackgroundResource(R.drawable.toggle_button_background_unselected);
        btnUpcoming.setTextColor(blackColor);
        // btnUpcoming.setTypeface(null, Typeface.NORMAL); // Consider this if setTextAppearance doesn't work reliably

        btnCompleted.setBackgroundResource(R.drawable.toggle_button_background_unselected);
        btnCompleted.setTextColor(blackColor);
        // btnCompleted.setTypeface(null, Typeface.NORMAL);

        btnCanceled.setBackgroundResource(R.drawable.toggle_button_background_unselected);
        btnCanceled.setTextColor(blackColor);
        // btnCanceled.setTypeface(null, Typeface.NORMAL);

        // Set selected button
        selectedButton.setBackgroundResource(R.drawable.toggle_button_background_selected);
        selectedButton.setTextColor(whiteColor);
        // selectedButton.setTypeface(null, Typeface.BOLD); // Consider this
    }

    // ✅ IMPROVEMENT: Update existing adapter instead of creating a new one
    private void updateBookingList(List<Booking> newList) {
        bookingsAdapter.updateData(newList); // Assumes you add an updateData method to BookingsAdapter
    }
}