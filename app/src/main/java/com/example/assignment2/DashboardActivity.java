package com.example.assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        userEmail = getIntent().getStringExtra("email");

        View cardProfile = findViewById(R.id.cardProfile);
        View cardMessages = findViewById(R.id.cardMessages);
        View cardSettings = findViewById(R.id.cardSettings);
        View cardAbout = findViewById(R.id.cardAbout);

        // Profile screen banne ke baad is line ko enable karenge
        cardProfile.setOnClickListener(v -> {
           Intent intent = new Intent(DashboardActivity.this, ProfileActivity.class);
           intent.putExtra("email", userEmail);
           startActivity(intent);
         });

        cardMessages.setOnClickListener(v ->
                Toast.makeText(this, "Messages module coming soon", Toast.LENGTH_SHORT).show());
        cardSettings.setOnClickListener(v ->
                Toast.makeText(this, "Settings module coming soon", Toast.LENGTH_SHORT).show());
        cardAbout.setOnClickListener(v ->
                Toast.makeText(this, "About module coming soon", Toast.LENGTH_SHORT).show());
    }
}