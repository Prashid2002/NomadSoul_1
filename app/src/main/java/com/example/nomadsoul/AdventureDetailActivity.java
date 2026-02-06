package com.example.nomadsoul;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.bumptech.glide.Glide;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.chip.Chip;

public class AdventureDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adventure_detail);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Get data from intent
        String title = getIntent().getStringExtra("title");
        String location = getIntent().getStringExtra("location");
        int imageResId = getIntent().getIntExtra("image", 0);

        // Find views
        CollapsingToolbarLayout collapsingToolbar = findViewById(R.id.collapsing_toolbar);
        ImageView ivAdventureImage = findViewById(R.id.ivAdventureImage);
        TextView tvAdventureTitle = findViewById(R.id.tvAdventureTitle);
        TextView tvAdventureRating = findViewById(R.id.tvAdventureRating);
        TextView tvAdventureInfo = findViewById(R.id.tvAdventureInfo);
        Chip chipActivityLevel = findViewById(R.id.chipActivityLevel);

        // Populate views
        collapsingToolbar.setTitle(title);
        tvAdventureTitle.setText(title);

        // Add dummy text for ratings and description
        tvAdventureRating.setText("4.9 (120 reviews)");
        tvAdventureInfo.setText("Experience the thrill of a lifetime with our guided tour through breathtaking landscapes. This is a full-day adventure suitable for intermediate explorers. Our expert guides will ensure your safety and provide you with an unforgettable experience. All equipment is included.");
        chipActivityLevel.setText("Medium");

        if (imageResId != 0) {
            Glide.with(this).load(imageResId).into(ivAdventureImage);
        }

    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
