package com.example.nomadsoul.Adapter; // Adjust package

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.example.nomadsoul.Modal.Journey; // Adjust package
import com.example.nomadsoul.R;
import java.util.List;

public class JourneyAdapter extends RecyclerView.Adapter<JourneyAdapter.JourneyViewHolder> {

    private Context context;
    private List<Journey> journeyList;

    public JourneyAdapter(Context context, List<Journey> journeyList) {
        this.context = context;
        this.journeyList = journeyList;
    }

    @NonNull
    @Override
    public JourneyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_journey_card, parent, false);
        return new JourneyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JourneyViewHolder holder, int position) {
        Journey journey = journeyList.get(position);

        holder.tvJourneyDateTime.setText(journey.getDateTime());
        holder.tvJourneyTitle.setText(journey.getTitle());
        holder.tvJourneyLocation.setText(journey.getLocation());
        holder.tvLikesCount.setText(journey.getLikesCount());
        holder.tvCommentsCount.setText(journey.getCommentsCount() + " Comments");

        int placeholderImage = R.drawable.img_placeholder; // Use a generic image placeholder

        List<String> imageUrls = journey.getImageUrls();
        if (imageUrls != null && !imageUrls.isEmpty()) {
            if (imageUrls.size() > 0) Glide.with(context).load(imageUrls.get(0)).placeholder(placeholderImage).error(placeholderImage).centerCrop().into(holder.ivJourneyMainImage);
            if (imageUrls.size() > 1) Glide.with(context).load(imageUrls.get(1)).placeholder(placeholderImage).error(placeholderImage).centerCrop().into(holder.ivJourneySubImage1);
            if (imageUrls.size() > 2) Glide.with(context).load(imageUrls.get(2)).placeholder(placeholderImage).error(placeholderImage).centerCrop().into(holder.ivJourneySubImage2);
            if (imageUrls.size() > 3) Glide.with(context).load(imageUrls.get(3)).placeholder(placeholderImage).error(placeholderImage).centerCrop().into(holder.ivJourneySubImage3);
            if (imageUrls.size() > 4) Glide.with(context).load(imageUrls.get(4)).placeholder(placeholderImage).error(placeholderImage).centerCrop().into(holder.ivJourneySubImage4);
        } else {
            // Load placeholders if no images
            Glide.with(context).load(placeholderImage).into(holder.ivJourneyMainImage);
            Glide.with(context).load(placeholderImage).into(holder.ivJourneySubImage1);
            Glide.with(context).load(placeholderImage).into(holder.ivJourneySubImage2);
            Glide.with(context).load(placeholderImage).into(holder.ivJourneySubImage3);
            Glide.with(context).load(placeholderImage).into(holder.ivJourneySubImage4);
        }

        // Clear existing chips and add new ones
        holder.chipGroupTags.removeAllViews();
        if (journey.getTags() != null) {
            for (String tag : journey.getTags()) {
                Chip chip = new Chip(context);
                chip.setText(tag);
                chip.setChipBackgroundColorResource(R.color.light_blue_tag);
                chip.setTextColor(context.getResources().getColor(R.color.text_blue_tag, null));
                chip.setChipStrokeWidth(0f);
                holder.chipGroupTags.addView(chip);
            }
        }

        // Handle clicks for comment, share etc.
        holder.ivComment.setOnClickListener(v -> Toast.makeText(context, "Comment on " + journey.getTitle(), Toast.LENGTH_SHORT).show());
        holder.ivShare.setOnClickListener(v -> Toast.makeText(context, "Share " + journey.getTitle(), Toast.LENGTH_SHORT).show());
        holder.itemView.setOnClickListener(v -> {
            // Handle journey card click
            // Toast.makeText(context, "View Journey: " + journey.getTitle(), Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return journeyList == null ? 0 : journeyList.size();
    }

    public void updateData(List<Journey> newJourneyList) {
        this.journeyList.clear();
        this.journeyList.addAll(newJourneyList);
        notifyDataSetChanged();
    }

    public static class JourneyViewHolder extends RecyclerView.ViewHolder {
        TextView tvJourneyDateTime, tvJourneyTitle, tvJourneyLocation, tvLikesCount, tvCommentsCount;
        ImageView ivJourneyMainImage, ivJourneySubImage1, ivJourneySubImage2, ivJourneySubImage3, ivJourneySubImage4;
        ImageView ivComment, ivShare;
        ChipGroup chipGroupTags;

        public JourneyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvJourneyDateTime = itemView.findViewById(R.id.tvJourneyDateTime);
            tvJourneyTitle = itemView.findViewById(R.id.tvJourneyTitle);
            tvJourneyLocation = itemView.findViewById(R.id.tvJourneyLocation);
            tvLikesCount = itemView.findViewById(R.id.tvLikesCount);
            tvCommentsCount = itemView.findViewById(R.id.tvCommentsCount);
            ivJourneyMainImage = itemView.findViewById(R.id.ivJourneyMainImage);
            ivJourneySubImage1 = itemView.findViewById(R.id.ivJourneySubImage1);
            ivJourneySubImage2 = itemView.findViewById(R.id.ivJourneySubImage2);
            ivJourneySubImage3 = itemView.findViewById(R.id.ivJourneySubImage3);
            ivJourneySubImage4 = itemView.findViewById(R.id.ivJourneySubImage4);
            ivComment = itemView.findViewById(R.id.ivComment);
            ivShare = itemView.findViewById(R.id.ivShare);
            chipGroupTags = itemView.findViewById(R.id.chipGroupTags); // Make sure you have this ID in item_journey_card.xml
        }
    }
}