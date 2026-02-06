package com.example.nomadsoul;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Run splash for 2 seconds
        new Handler().postDelayed(() -> {
            // Corrected: Launch LoginActivity from the same app module
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);
            finish(); // close splash so user can’t go back to it
        }, 2000); // 2000 milliseconds = 2 seconds
    }
}
