package com.example.nomadsoul.Adapter; // Adjust package name

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.nomadsoul.Modal.Booking; // Adjust package name
import com.example.nomadsoul.R;
import java.util.List;

public class BookingsAdapter extends RecyclerView.Adapter<BookingsAdapter.BookingViewHolder> {

    private Context context;
    private List<Booking> bookingList;

    public BookingsAdapter(Context context, List<Booking> bookingList) {
        this.context = context;
        this.bookingList = bookingList;
    }

    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_booking_card, parent, false);
        return new BookingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        Booking booking = bookingList.get(position);

        holder.tvTitle.setText(booking.getTitle());
        holder.tvPrice.setText(booking.getPrice());
        holder.tvLocation.setText(booking.getLocation());

        // Construct date string (with time if available)
        String dateText = booking.getDate();
        if (booking.getTime() != null && !booking.getTime().isEmpty()) {
            dateText += " • " + booking.getTime();
        }
        holder.tvDate.setText(dateText);

        // Load image
        Glide.with(context)
                .load(booking.getImageUrl())
                .placeholder(R.drawable.img_placeholder) // Replace with actual placeholder
                .error(R.drawable.img_placeholder)       // Replace with actual error image
                .centerCrop() // Added centerCrop for better image fitting
                .into(holder.ivImage);

        // Set booking type icon based on Enum
        switch (booking.getType()) {
            case HOMESTAY:
                holder.ivTypeIcon.setImageResource(R.drawable.ic_home); // Ensure you have this drawable
                break;
            case RAFTING:
                holder.ivTypeIcon.setImageResource(R.drawable.ic_rafting); // Ensure you have this drawable
                break;
            case OTHER: // Handle the default/other case explicitly if needed
            default:
                holder.ivTypeIcon.setImageResource(R.drawable.ic_other_activity); // Ensure you have this drawable
                break;
        }

        // Handle "View Details" click
        holder.tvViewDetails.setOnClickListener(v -> {
            // Implement logic to view booking details
            // Example:
            // Intent intent = new Intent(context, BookingDetailActivity.class);
            // intent.putExtra("BOOKING_ID", booking.getId()); // Assuming your Booking has an ID
            // context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        // Return 0 if the list is null to prevent crashes
        return bookingList == null ? 0 : bookingList.size();
    }

    // ✅ ADDED: Method to update the adapter's data
    public void updateData(List<Booking> newBookingList) {
        if (newBookingList != null) {
            this.bookingList.clear();
            this.bookingList.addAll(newBookingList);
            notifyDataSetChanged(); // Use DiffUtil for better performance on large/frequent updates
        }
    }

    public static class BookingViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImage;
        ImageView ivTypeIcon;
        TextView tvTitle;
        TextView tvDate;
        TextView tvLocation;
        TextView tvPrice;
        TextView tvViewDetails;

        public BookingViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImage = itemView.findViewById(R.id.ivBookingImage);
            ivTypeIcon = itemView.findViewById(R.id.ivBookingTypeIcon);
            tvTitle = itemView.findViewById(R.id.tvBookingTitle);
            tvDate = itemView.findViewById(R.id.tvBookingDate);
            tvLocation = itemView.findViewById(R.id.tvBookingLocation);
            tvPrice = itemView.findViewById(R.id.tvBookingPrice);
            tvViewDetails = itemView.findViewById(R.id.tvViewDetails);
        }
    }
}