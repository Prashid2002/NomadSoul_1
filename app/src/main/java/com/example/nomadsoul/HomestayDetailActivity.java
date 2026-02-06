package com.example.nomadsoul;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.bumptech.glide.Glide;
import com.google.android.material.appbar.CollapsingToolbarLayout;

public class HomestayDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homestay_detail);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Get data from intent
        String title = getIntent().getStringExtra("title");
        String rating = getIntent().getStringExtra("rating");
        String price = getIntent().getStringExtra("price");
        int imageResId = getIntent().getIntExtra("image", 0);

        // Find views
        CollapsingToolbarLayout collapsingToolbar = findViewById(R.id.collapsing_toolbar);
        ImageView ivHomestayImage = findViewById(R.id.ivHomestayImage);
        TextView tvHomestayTitle = findViewById(R.id.tvHomestayTitle);
        TextView tvHomestayRating = findViewById(R.id.tvHomestayRating);
        TextView tvHomestayPrice = findViewById(R.id.tvHomestayPrice);
        TextView tvHomestayInfo = findViewById(R.id.tvHomestayInfo);

        // Populate views
        collapsingToolbar.setTitle(title);
        tvHomestayTitle.setText(title);
        tvHomestayRating.setText("⭐ " + rating + " (95 reviews)");
        tvHomestayPrice.setText(price);
        tvHomestayInfo.setText("Escape to our beautiful mountain-side homestay, offering panoramic views and a serene environment. Perfect for a weekend getaway or a long, relaxing vacation. Enjoy home-cooked meals and explore nearby hiking trails.");


        if (imageResId != 0) {
            Glide.with(this).load(imageResId).into(ivHomestayImage);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
