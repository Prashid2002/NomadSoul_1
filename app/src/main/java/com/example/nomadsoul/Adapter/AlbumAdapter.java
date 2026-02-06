package com.example.nomadsoul.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.nomadsoul.Modal.Album;
import com.example.nomadsoul.R;
import java.util.List;

public class AlbumAdapter extends RecyclerView.Adapter<AlbumAdapter.AlbumViewHolder> {

    private Context context;
    private List<Album> albumList;

    public AlbumAdapter(Context context, List<Album> albumList) {
        this.context = context;
        this.albumList = albumList;
    }

    @NonNull
    @Override
    public AlbumViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_album_card, parent, false);
        return new AlbumViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AlbumViewHolder holder, int position) {
        Album album = albumList.get(position);
        holder.tvAlbumTitle.setText(album.getTitle());

        List<String> imageUrls = album.getImageUrls();
        int placeholderImage = R.drawable.img_placeholder;

        // Load images safely
        loadAndClearImage(holder.ivAlbumImage1, imageUrls, 0, placeholderImage);
        loadAndClearImage(holder.ivAlbumImage2, imageUrls, 1, placeholderImage);
        loadAndClearImage(holder.ivAlbumImage3, imageUrls, 2, placeholderImage);
        loadAndClearImage(holder.ivAlbumImage4, imageUrls, 3, placeholderImage);

        if (album.getExtraImageCount() > 0) {
            holder.tvAlbumImageCount.setText("+" + album.getExtraImageCount());
            holder.rlImageOverlay.setVisibility(View.VISIBLE);
        } else {
            holder.tvAlbumImageCount.setText("");
            holder.rlImageOverlay.setVisibility(View.GONE);
        }

        holder.itemView.setOnClickListener(v -> {
            // Handle album click
        });
    }

    private void loadAndClearImage(ImageView imageView, List<String> urls, int index, int placeholder) {
        if (urls != null && index < urls.size()) {
            Glide.with(context)
                    .load(urls.get(index))
                    .placeholder(placeholder)
                    .error(placeholder)
                    .centerCrop()
                    .into(imageView);
        } else {
            Glide.with(context).load(placeholder).into(imageView);
        }
    }

    @Override
    public int getItemCount() {
        return albumList == null ? 0 : albumList.size();
    }

    public static class AlbumViewHolder extends RecyclerView.ViewHolder {
        ImageView ivAlbumImage1, ivAlbumImage2, ivAlbumImage3, ivAlbumImage4;
        TextView tvAlbumTitle, tvAlbumImageCount;
        View rlImageOverlay;

        public AlbumViewHolder(@NonNull View itemView) {
            super(itemView);
            ivAlbumImage1 = itemView.findViewById(R.id.ivAlbumImage1);
            ivAlbumImage2 = itemView.findViewById(R.id.ivAlbumImage2);
            ivAlbumImage3 = itemView.findViewById(R.id.ivAlbumImage3);
            ivAlbumImage4 = itemView.findViewById(R.id.ivAlbumImage4);
            tvAlbumTitle = itemView.findViewById(R.id.tvAlbumTitle);
            tvAlbumImageCount = itemView.findViewById(R.id.tvAlbumImageCount);
            rlImageOverlay = itemView.findViewById(R.id.rlImageOverlay);
        }
    }
}
