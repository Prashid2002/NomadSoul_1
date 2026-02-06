// TopRatedStayAdapter.java
package com.example.nomadsoul.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button; // Import Button if needed for btnBookNow
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

// ✅ 1. Import Glide
import com.bumptech.glide.Glide;

import com.example.nomadsoul.Modal.Stay;
import com.example.nomadsoul.R;

import java.util.List;
import java.util.Locale; // Import Locale for formatting

public class TopRatedStayAdapter extends RecyclerView.Adapter<TopRatedStayAdapter.StayViewHolder> {

    private Context context;
    private List<Stay> stayList;

    public TopRatedStayAdapter(Context context, List<Stay> stayList) {
        this.context = context;
        this.stayList = stayList;
    }

    @NonNull
    @Override
    public StayViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_top_rated_stay, parent, false);
        return new StayViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StayViewHolder holder, int position) {
        Stay stay = stayList.get(position);
        holder.titleTextView.setText(stay.getTitle());

        // ✅ 2. Load image using Glide
        Glide.with(context)
                .load(stay.getImageUrl()) // Use the URL from your Stay object
                .placeholder(R.drawable.img_placeholder) // Add a placeholder
                .error(R.drawable.img_placeholder) // Add an error image
                .centerCrop() // Or another scale type
                .into(holder.imageView);

        // ✅ 3. Set rating (assuming you add tvRating TextView in ViewHolder)
        if (holder.ratingTextView != null) {
            holder.ratingTextView.setText(String.format(Locale.US, "%.1f", stay.getRating()));
        }

        // Add OnClickListener for btnBookNow if needed
        // if (holder.bookNowButton != null) {
        //     holder.bookNowButton.setOnClickListener(v -> { /* Handle click */ });
        // }
    }

    @Override
    public int getItemCount() {
        return stayList.size();
    }

    // ViewHolder class
    public static class StayViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView titleTextView;
        TextView ratingTextView; // ✅ Add rating TextView
        // Button bookNowButton; // ✅ Add Button if you have one

        public StayViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.ivStayImage);
            titleTextView = itemView.findViewById(R.id.tvStayTitle);
            // ✅ Find rating TextView by its ID from item_top_rated_stay.xml
            ratingTextView = itemView.findViewById(R.id.tvRating);
            // ✅ Find Button by its ID
            // bookNowButton = itemView.findViewById(R.id.btnBookNow);
        }
    }
}