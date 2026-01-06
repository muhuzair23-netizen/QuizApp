package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class HomeActivity extends AppCompatActivity {

    private Button easyButton, mediumButton, hardButton, logoutButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        easyButton = findViewById(R.id.easybutton);
        mediumButton = findViewById(R.id.mediumbutton);
        hardButton = findViewById(R.id.hardbutton);
        logoutButton = findViewById(R.id.logoutButton); // Initialize the logout button

        // Easy button click listener
        easyButton.setOnClickListener(view -> {
            Intent intent = new Intent(HomeActivity.this, QuizActivity.class);
            intent.putExtra("difficulty", "easy");
            startActivity(intent);
        });

        // Medium button click listener
        mediumButton.setOnClickListener(view -> {
            Intent intent = new Intent(HomeActivity.this, QuizActivity.class);
            intent.putExtra("difficulty", "medium");
            startActivity(intent);
        });

        // Hard button click listener
        hardButton.setOnClickListener(view -> {
            Intent intent = new Intent(HomeActivity.this, QuizActivity.class);
            intent.putExtra("difficulty", "hard");
            startActivity(intent);
        });

        // Logout button click listener
        logoutButton.setOnClickListener(view -> {
            // Logout the user from Firebase
            FirebaseAuth.getInstance().signOut();

            // Redirect to LoginActivity after logout
            Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
            startActivity(intent);
            finish(); // Close the current HomeActivity
        });
    }
}
