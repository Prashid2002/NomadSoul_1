package com.example.vendordashboard;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.vendordashboard.Listing;
import com.example.vendordashboard.R;
import com.google.android.material.chip.Chip;

import java.util.List;

public class ListingAdapter extends RecyclerView.Adapter<ListingAdapter.ViewHolder> {

    private List<Listing> listingList;
    private Context context;

    // --- FIX IS HERE ---
    // The constructor must accept BOTH List and Context
    public ListingAdapter(List<Listing> listingList, Context context) {
        this.listingList = listingList;
        this.context = context;
    }
    // -------------------

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_listing_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Listing listing = listingList.get(position);

        holder.tvTitle.setText(listing.getTitle());
        holder.tvLocation.setText(listing.getLocation());
        holder.tvPrice.setText("₹ " + listing.getPrice());

        // --- STATUS LOGIC ---
        String status = listing.getStatus();
        holder.chipStatus.setText(status);

        if ("APPROVED".equals(status)) {
            // Green for Approved
            holder.chipStatus.setChipBackgroundColorResource(R.color.lGreen);
        } else if ("PENDING".equals(status)) {
            // Orange/Yellow for Pending
            holder.chipStatus.setChipBackgroundColorResource(android.R.color.holo_orange_light);
        } else if ("REJECTED".equals(status)) {
            // Red for Rejected
            holder.chipStatus.setChipBackgroundColorResource(android.R.color.holo_red_light);
        } else {
            // Gray for unknown
            holder.chipStatus.setChipBackgroundColorResource(android.R.color.darker_gray);
        }
        // --------------------

        // Load Image
        if (listing.getImageUrls() != null && !listing.getImageUrls().isEmpty()) {
            Glide.with(context)
                    .load(listing.getImageUrls().get(0))
                    .placeholder(R.drawable.img_placeholder)
                    .into(holder.ivImage);
        } else {
            holder.ivImage.setImageResource(R.drawable.img_placeholder);
        }
    }
    @Override
    public int getItemCount() {
        return listingList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvLocation, tvPrice;
        ImageView ivImage;
        Chip chipStatus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvListingTitle);
            tvLocation = itemView.findViewById(R.id.tvListingLocation);
            tvPrice = itemView.findViewById(R.id.tvListingPrice);
            ivImage = itemView.findViewById(R.id.ivListingImage);
            chipStatus = itemView.findViewById(R.id.chipStatus);
        }
    }
}