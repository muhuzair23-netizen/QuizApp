package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    private TextView scoreTextView;
    private Button replayButton, homeButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        // Initialize UI elements
        scoreTextView = findViewById(R.id.scoreTextView);
        replayButton = findViewById(R.id.replayButton);
        homeButton = findViewById(R.id.homeButton);

        // Get the score and total questions from the intent
        int score = getIntent().getIntExtra("score", 0);
        int totalQuestions = getIntent().getIntExtra("totalQuestions", 0);

        // Display the score
        scoreTextView.setText("Your score: " + score + "/" + totalQuestions);

        // Handle Replay button click
        replayButton.setOnClickListener(view -> {
            String difficulty = getIntent().getStringExtra("difficulty"); // Get the difficulty from the intent
            Intent replayIntent = new Intent(ResultActivity.this, QuizActivity.class);
            replayIntent.putExtra("difficulty", difficulty); // Pass the difficulty level again
            startActivity(replayIntent);
            finish(); // Close the result screen
        });

        // Handle Home button click
        homeButton.setOnClickListener(view -> {
            Intent homeIntent = new Intent(ResultActivity.this, HomeActivity.class);
            startActivity(homeIntent); // Go to Home Activity
            finish(); // Close the result screen
        });
    }
}
