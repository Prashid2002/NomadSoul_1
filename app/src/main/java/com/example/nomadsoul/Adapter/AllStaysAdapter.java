package com.example.nomadsoul.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide; // Make sure Glide is imported

import com.example.nomadsoul.Modal.Stay;
import com.example.nomadsoul.R;

import java.util.List;
import java.util.Locale;

public class AllStaysAdapter extends RecyclerView.Adapter<AllStaysAdapter.StayViewHolder> {

    private Context context;
    private List<Stay> stayList;

    public AllStaysAdapter(Context context, List<Stay> stayList) {
        this.context = context;
        this.stayList = stayList;
    }

    @NonNull
    @Override
    public StayViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_stay_card, parent, false);
        return new StayViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StayViewHolder holder, int position) {
        Stay stay = stayList.get(position);

        // Set Text Fields
        holder.titleTextView.setText(stay.getTitle());
        holder.priceTextView.setText(stay.getPrice());
        holder.perNightTextView.setText("/ night"); // Set the "/ night" text
        holder.ratingTextView.setText(String.format(Locale.US, "%.2f", stay.getRating()));
        holder.reviewsTextView.setText(String.format(Locale.US, "(%d reviews)", stay.getReviewCount()));
        holder.locationDistanceTextView.setText(String.format("%s • %s", stay.getLocation(), stay.getDistance()));
        holder.availabilityTextView.setText(stay.getAvailability());

        // Load image using Glide
        Glide.with(context)
                .load(stay.getImageUrl())
                .placeholder(R.drawable.a2) // Use your placeholder
                .error(R.drawable.a2)       // Use an error image
                .centerCrop()
                .into(holder.imageView);

        // Optional: Add OnClickListener for favorite icon
        holder.favoriteImageView.setOnClickListener(v -> {
            // Handle favorite button click - change icon, save state, etc.
            // Example: toggle icon (you'll need filled/outline heart drawables)
            // holder.favoriteImageView.setImageResource(R.drawable.ic_heart_filled);
        });
    }

    @Override
    public int getItemCount() {
        return stayList.size();
    }

    // ViewHolder class
    public static class StayViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        ImageView favoriteImageView; // ✅ Added
        TextView titleTextView;
        TextView ratingTextView;
        TextView reviewsTextView;      // ✅ Added
        TextView locationDistanceTextView; // ✅ Added
        TextView availabilityTextView; // ✅ Added
        TextView priceTextView;
        TextView perNightTextView;   // ✅ Added

        public StayViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.ivStayImageLarge);
            favoriteImageView = itemView.findViewById(R.id.ivFavorite); // ✅ Found
            titleTextView = itemView.findViewById(R.id.tvStayTitleLarge);
            ratingTextView = itemView.findViewById(R.id.tvRatingLarge);
            reviewsTextView = itemView.findViewById(R.id.tvReviews);      // ✅ Found
            locationDistanceTextView = itemView.findViewById(R.id.tvLocationDistance); // ✅ Found
            availabilityTextView = itemView.findViewById(R.id.tvAvailability); // ✅ Found
            priceTextView = itemView.findViewById(R.id.tvPrice);
            perNightTextView = itemView.findViewById(R.id.tvPerNight);   // ✅ Found
        }
    }
}