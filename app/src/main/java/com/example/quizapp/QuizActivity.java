package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class QuizActivity extends AppCompatActivity {

    private TextView questionTextView, timerTextView;
    private RadioGroup answerRadioGroup;
    private Button nextButton;

    private CountDownTimer countDownTimer; // Timer for each question
    private long timeLeft = 10000; // 10 seconds for each question

    private int currentQuestionIndex = 0;
    private int score = 0; // Variable to track score
    private String[] questions;
    private String[][] options;
    private int[] correctAnswers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        // Initialize UI elements
        questionTextView = findViewById(R.id.questionTextView);
        timerTextView = findViewById(R.id.timerTextView);
        answerRadioGroup = findViewById(R.id.answerRadioGroup);
        nextButton = findViewById(R.id.nextButton);

        // Get the selected difficulty from the intent
        String difficulty = getIntent().getStringExtra("difficulty");

        // Initialize quiz data based on the selected difficulty
        initializeQuizData(difficulty);

        // Load the first question
        loadQuestion();

        // Handle Next button click
        nextButton.setOnClickListener(view -> {
            if (answerRadioGroup.getCheckedRadioButtonId() != -1) { // Ensure an option is selected
                checkAnswer();
                currentQuestionIndex++;
                if (currentQuestionIndex < questions.length) {
                    loadQuestion();
                } else {
                    showResult(); // If no more questions, show the result
                }
            }
        });
    }

    private void initializeQuizData(String difficulty) {
        // Define different question sets for easy, medium, and hard
        if ("easy".equals(difficulty)) {
            questions = new String[]{
                    "What is the capital of France?",
                    "What is the capital of Japan?",
                    "What is the capital of United States?",
                    "What is the capital of Germany?",
                    "What is the capital of Canada?",
                    "What is the capital of Italy?",
                    "What is the capital of United Kingdom?",
                    "What is the capital of Australia?",
                    "What is the capital of India?",
                    "What is the capital of Brazil?"
            };
            options = new String[][]{
                    {"Paris", "London", "Berlin", "Madrid"},
                    {"Tokyo", "Beijing", "Seoul", "Bangkok"},
                    {"Washington D.C", "NewYork", "Los Angeles", "Chicago"},
                    {"Berlin", "Munich", "Frankfurt", "Hamburg"},
                    {"Toronto", "Ottawa", "Montreal", "Vancouver"},
                    {"Rome", "Venice", "Florence", "Milan"},
                    {"London", "Edinburgh", "Dublin", "Cardiff"},
                    {"Sydney", "Melbourne", "Canberra", "Brisbane"},
                    {"New Delhi", "Mumbai", "Bangalore", "Chennai"},
                    {"Rio de Janeiro", "São Paulo", "Brasília", "Buenos Aires"}
            };
            correctAnswers = new int[]{0,0,0,0,1,0,0,2,0,2}; // Index of correct answers (0-based)
        } else if ("medium".equals(difficulty)) {
            questions = new String[]{
                    "What is the capital of South Africa?",
                    "What is the capital of Argentina?",
                    "What is the capital of Spain?",
                    "What is the capital of Russia?",
                    "What is the capital of Mexico?",
                    "What is the capital of Saudi Arabia?",
                    "What is the capital of Egypt?",
                    "What is the capital of Sweden?",
                    "What is the capital of Portugal?",
                    "What is the capital of Indonesia?"
            };

            options = new String[][]{
                    {"Pretoria", "Cape Town", "Bloemfontein", "Johannesburg"},
                    {"Buenos Aires", "Cordoba", "Rosario", "Mendoza"},
                    {"Madrid", "Barcelona", "Seville", "Valencia"},
                    {"Moscow", "St. Petersburg", "Novosibirsk", "Vladivostok"},
                    {"Mexico City", "Cancun", "Guadalajara", "Monterrey"},
                    {"Riyadh", "Jeddah", "Mecca", "Medina"},
                    {"Cairo", "Alexandria", "Giza", "Luxor"},
                    {"Stockholm", "Gothenburg", "Malmö", "Uppsala"},
                    {"Lisbon", "Porto", "Braga", "Faro"},
                    {"Jakarta", "Bali", "Surabaya", "Medan"}
            };

            correctAnswers = new int[]{1,0,0,0,0,0,0,0,0,0}; // Correct answers for medium questions
        } else if ("hard".equals(difficulty)) {
            questions = new String[]{
                    "What is the capital of Bhutan?",
                    "What is the capital of Belarus?",
                    "What is the capital of Iceland?",
                    "What is the capital of Sri Lanka?",
                    "What is the capital of Latvia?",
                    "What is the capital of Nepal?",
                    "What is the capital of Kazakhstan?",
                    "What is the capital of Paraguay?",
                    "What is the capital of Yemen?",
                    "What is the capital of Maldives?"
            };

            options = new String[][]{
                    {"Thimphu", "Paro", "Punakha", "Phuentsholing"},
                    {"Minsk", "Brest", "Vitebsk", "Gomel"},
                    {"Reykjavik", "Akureyri", "Hafnarfjordur", "Kopavogur"},
                    {"Colombo", "Kandy", "Jaffna", "Sri Jayawardenepura Kotte"},
                    {"Riga", "Daugavpils", "Liepaja", "Jelgava"},
                    {"Kathmandu", "Pokhara", "Lalitpur", "Bhaktapur"},
                    {"Nur-Sultan", "Almaty", "Shymkent", "Karaganda"},
                    {"Asunción", "Ciudad del Este", "Encarnación", "Concepción"},
                    {"Sana'a", "Aden", "Taiz", "Al Hudaydah"},
                    {"Malé", "Addu City", "Fuvahmulah", "Hinnavaru"}
            };

            correctAnswers = new int[]{0,0,0,3,0,0,0,0,0,0}; // Correct answers for hard questions
        }
    }

    private void loadQuestion() {
        if (countDownTimer != null) {
            countDownTimer.cancel(); // Cancel any existing timer
        }

        if (currentQuestionIndex < questions.length) {
            // Set the question and options
            questionTextView.setText(questions[currentQuestionIndex]);
            ((RadioButton) answerRadioGroup.getChildAt(0)).setText(options[currentQuestionIndex][0]);
            ((RadioButton) answerRadioGroup.getChildAt(1)).setText(options[currentQuestionIndex][1]);
            ((RadioButton) answerRadioGroup.getChildAt(2)).setText(options[currentQuestionIndex][2]);
            ((RadioButton) answerRadioGroup.getChildAt(3)).setText(options[currentQuestionIndex][3]);

            // Reset and start the timer
            timeLeft = 10000; // Reset to 10 seconds
            startTimer();
        }
    }

    private void startTimer() {
        countDownTimer = new CountDownTimer(timeLeft, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeft = millisUntilFinished;
                timerTextView.setText(String.valueOf(timeLeft / 1000)); // Update the timer TextView
            }

            @Override
            public void onFinish() {
                timerTextView.setText("0");
                checkAnswer(); // Automatically check the answer when time runs out
                currentQuestionIndex++;
                if (currentQuestionIndex < questions.length) {
                    loadQuestion();
                } else {
                    showResult(); // Show result if all questions are answered
                }
            }
        }.start();
    }

    private void checkAnswer() {
        // Get the selected answer
        int selectedAnswer = answerRadioGroup.indexOfChild(findViewById(answerRadioGroup.getCheckedRadioButtonId()));
        if (selectedAnswer == correctAnswers[currentQuestionIndex]) {
            score++; // Increment score for correct answer
        }
        answerRadioGroup.clearCheck(); // Clear selection for the next question
    }

    private void showResult() {
        // Show a toast with the score or navigate to a ResultActivity
        Toast.makeText(QuizActivity.this, "Your score: " + score + "/" + questions.length, Toast.LENGTH_LONG).show();

        // Pass score, total questions, and difficulty level to the result screen
        Intent intent = new Intent(QuizActivity.this, ResultActivity.class);
        intent.putExtra("score", score); // Pass score to the result activity
        intent.putExtra("totalQuestions", questions.length); // Pass total questions
        intent.putExtra("difficulty", getIntent().getStringExtra("difficulty")); // Pass difficulty level
        startActivity(intent);
        finish();
    }
}
