package com.example.nomadsoul.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nomadsoul.AdventureDetailActivity;
import com.example.nomadsoul.Modal.AdventureModel;
import com.example.nomadsoul.R;

import java.util.ArrayList;

public class AdventureAdapter extends RecyclerView.Adapter<AdventureAdapter.ViewHolder> {

    ArrayList<AdventureModel> list;
    Context context;

    public AdventureAdapter(ArrayList<AdventureModel> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public AdventureAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_featured_adventure, parent, false);
        return new AdventureAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdventureAdapter.ViewHolder holder, int position) {
        AdventureModel model = list.get(position);
        holder.txtTitle.setText(model.getTitle());
        holder.txtLocation.setText(model.getLocation());
        holder.txtPrice.setText(model.getPrice());
        holder.imgAdventure.setImageResource(model.getImage());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, AdventureDetailActivity.class);
            intent.putExtra("title", model.getTitle());
            intent.putExtra("location", model.getLocation());
            intent.putExtra("image", model.getImage());
            // Add other details as needed
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgAdventure;
        TextView txtTitle, txtLocation, txtPrice;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgAdventure = itemView.findViewById(R.id.imgAdventure);
            txtTitle = itemView.findViewById(R.id.txtAdventureTitle);
            txtLocation = itemView.findViewById(R.id.txtAdventureLocation);
            txtPrice = itemView.findViewById(R.id.txtAdventurePrice);
        }
    }
}
