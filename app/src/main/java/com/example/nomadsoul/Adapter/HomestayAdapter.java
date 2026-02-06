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

import com.example.nomadsoul.HomestayDetailActivity;
import com.example.nomadsoul.Modal.HomestayModel;
import com.example.nomadsoul.R;

import java.util.ArrayList;

public class HomestayAdapter extends RecyclerView.Adapter<HomestayAdapter.ViewHolder> {

    ArrayList<HomestayModel> list;
    Context context;

    public HomestayAdapter(ArrayList<HomestayModel> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public HomestayAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_homestay, parent, false);
        return new HomestayAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HomestayAdapter.ViewHolder holder, int position) {
        HomestayModel model = list.get(position);
        holder.txtTitle.setText(model.getTitle());
        holder.txtRating.setText("⭐ " + model.getRating());
        holder.txtPrice.setText(model.getPrice());
        holder.imgHomestay.setImageResource(model.getImage());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, HomestayDetailActivity.class);
            intent.putExtra("title", model.getTitle());
            intent.putExtra("rating", model.getRating());
            intent.putExtra("price", model.getPrice());
            intent.putExtra("image", model.getImage());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgHomestay;
        TextView txtTitle, txtRating, txtPrice;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgHomestay = itemView.findViewById(R.id.imgHomestay);
            txtTitle = itemView.findViewById(R.id.txtHomestayTitle);
            txtRating = itemView.findViewById(R.id.txtHomestayRating);
            txtPrice = itemView.findViewById(R.id.txtHomestayPrice);
        }
    }
}
