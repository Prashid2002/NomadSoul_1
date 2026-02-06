package com.example.nomadsoul.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.nomadsoul.Modal.ExploreItem;
import com.example.nomadsoul.R;

import java.util.List;

public class ExploreAdapter extends RecyclerView.Adapter<ExploreAdapter.ExploreViewHolder> {

    private Context context;
    private List<ExploreItem> exploreItemList;
    private OnItemClickListener onItemClickListener;

    public interface OnItemClickListener {
        void onItemClick(ExploreItem item);
    }

    public ExploreAdapter(Context context, List<ExploreItem> exploreItemList, OnItemClickListener onItemClickListener) {
        this.context = context;
        this.exploreItemList = exploreItemList;
        this.onItemClickListener = onItemClickListener;
    }

    @NonNull
    @Override
    public ExploreViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_explore_card, parent, false);
        return new ExploreViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExploreViewHolder holder, int position) {
        ExploreItem item = exploreItemList.get(position);

        holder.title.setText(item.getTitle());

        Glide.with(context)
                .load(item.getImageUrl())
                .placeholder(R.drawable.a2)
                .centerCrop()
                .into(holder.imageView);

        holder.cardView.setOnClickListener(v -> onItemClickListener.onItemClick(item));
    }

    @Override
    public int getItemCount() {
        return exploreItemList.size();
    }

    public static class ExploreViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView title;
        CardView cardView;

        public ExploreViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cardView);
            imageView = itemView.findViewById(R.id.imgExplore);
            title = itemView.findViewById(R.id.tvTitle);
        }
    }
}
