package com.example.a2danatomyarx;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView; // This import might not be needed if not used
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList; // NEW: Import ArrayList
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class QuizActivity extends AppCompatActivity {

    private QuizDatabaseHelper dbHelper;
    private List<QuestionItem> questionList;
    private String username;
    private List<Integer> answeredQuestionIds = new ArrayList<>(); // NEW: Already added this, good!

    private TextView countdownTextView;
    private TextView timerTextView;
    private LinearLayout questionsContainer; // To dynamically add question views
    private Button submitButton;
    private Button viewScoreboardButton;

    private CountDownTimer quizTimer;
    private long timeLeftInMillis = 5 * 60 * 1000; // 5 minutes in milliseconds
    private boolean timerRunning;

    private static final int INITIAL_COUNTDOWN_TIME = 3; // 3-2-1 countdown

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz); // Make sure this layout file is created

        dbHelper = new QuizDatabaseHelper(this); // Initialize database helper

        // Get username from the Intent
        if (getIntent().hasExtra("USERNAME")) {
            username = getIntent().getStringExtra("USERNAME");
            Toast.makeText(this, "Welcome, " + username + "!", Toast.LENGTH_SHORT).show();
        } else {
            // Handle case where username is not passed (e.g., if launched directly)
            username = "Guest";
            Toast.makeText(this, "Welcome, Guest!", Toast.LENGTH_SHORT).show();
        }

        countdownTextView = findViewById(R.id.countdownTextView);
        timerTextView = findViewById(R.id.timerTextView);
        questionsContainer = findViewById(R.id.questionsContainer);
        submitButton = findViewById(R.id.submitButton);
        viewScoreboardButton = findViewById(R.id.viewScoreboardButton);

        viewScoreboardButton.setVisibility(View.GONE); // Hide initially

        // Start the initial 3-2-1 countdown
        startInitialCountdown();

        // The submit button logic now acts as the 'check answers and finish quiz' button
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                submitQuiz(); // This method will handle checking answers and finalizing quiz
            }
        });

        viewScoreboardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(QuizActivity.this, ScoreboardActivity.class);
                // Optionally pass current user's name/score to highlight on scoreboard
                startActivity(intent);
                finish(); // Close QuizActivity
            }
        });
    }

    private void startInitialCountdown() {
        countdownTextView.setVisibility(View.VISIBLE);
        timerTextView.setVisibility(View.GONE); // Hide main timer during countdown
        questionsContainer.setVisibility(View.GONE); // Hide questions during countdown
        submitButton.setVisibility(View.GONE); // Hide submit button during countdown

        new CountDownTimer(INITIAL_COUNTDOWN_TIME * 1000 + 1000, 1000) { // +1000 for the '0'
            @Override
            public void onTick(long millisUntilFinished) {
                int seconds = (int) (millisUntilFinished / 1000) - 1; // Show 3, 2, 1...
                if (seconds >= 0) {
                    countdownTextView.setText(String.valueOf(seconds));
                }
            }

            @Override
            public void onFinish() {
                countdownTextView.setVisibility(View.GONE);
                timerTextView.setVisibility(View.VISIBLE);
                questionsContainer.setVisibility(View.VISIBLE);
                submitButton.setVisibility(View.VISIBLE);

                loadQuestionsAndStartQuiz();
            }
        }.start();
    }

    private void loadQuestionsAndStartQuiz() {
        // Fetch questions the user hasn't answered yet using the new database method
        questionList = dbHelper.getUnansweredQuestions(username);

        // Important: If the user has answered ALL questions, or not enough unanswered questions are left (e.g., less than 10)
        // we'll "reset" their progress so they can play all questions again.
        if (questionList.isEmpty() || questionList.size() < 10) { // NEW: Check if not enough questions for a full quiz
            // This method clears the user's answered history
            dbHelper.resetAnsweredQuestionsForUser(username);
            // Now, get ALL questions again, because their history is reset
            questionList = dbHelper.getAllQuestions(); // We get ALL questions as a fallback
            Toast.makeText(this, "You've answered all questions! Starting fresh.", Toast.LENGTH_LONG).show();
        }

        // Shuffle the list of questions (always shuffle, whether new or all)
        Collections.shuffle(questionList);

        // Ensure we only take 10 questions for the current quiz session, after shuffling
        if (questionList.size() > 10) {
            questionList = questionList.subList(0, 10);
        }

        // NEW: Clear the list of answered questions for the *current* quiz session before starting
        answeredQuestionIds.clear();

        displayQuestions();
        startQuizTimer();
    }

    private void displayQuestions() {
        questionsContainer.removeAllViews(); // Clear any existing views

        for (int i = 0; i < questionList.size(); i++) {
            final QuestionItem question = questionList.get(i);

            // Create TextView for question number and text
            TextView questionNumberTextView = new TextView(this);
            questionNumberTextView.setTextSize(18);
            questionNumberTextView.setTextAppearance(this, android.R.style.TextAppearance_Material_Headline); // Bold style
            questionNumberTextView.setText((i + 1) + ". " + question.getQuestion());
            questionNumberTextView.setPadding(0, 16, 0, 8); // Top/bottom padding
            questionsContainer.addView(questionNumberTextView);

            // Create RadioGroup for options
            RadioGroup radioGroup = new RadioGroup(this);
            radioGroup.setTag(i); // Tag the RadioGroup with the question index for later retrieval

            // Create RadioButtons for options
            RadioButton rb1 = new RadioButton(this);
            rb1.setText(question.getOption1());
            rb1.setId(View.generateViewId()); // Generate unique ID
            radioGroup.addView(rb1);

            RadioButton rb2 = new RadioButton(this);
            rb2.setText(question.getOption2());
            rb2.setId(View.generateViewId());
            radioGroup.addView(rb2);

            RadioButton rb3 = new RadioButton(this);
            rb3.setText(question.getOption3());
            rb3.setId(View.generateViewId());
            radioGroup.addView(rb3);

            RadioButton rb4 = new RadioButton(this);
            rb4.setText(question.getOption4());
            rb4.setId(View.generateViewId());
            radioGroup.addView(rb4);

            questionsContainer.addView(radioGroup);

            // Add a separator for better readability between questions
            View separator = new View(this);
            separator.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    (int) getResources().getDisplayMetrics().density * 1 // 1dp height
            ));
            separator.setBackgroundColor(getResources().getColor(android.R.color.darker_gray));
            separator.setPadding(0, 16, 0, 16);
            questionsContainer.addView(separator);
        }
    }

    private void startQuizTimer() {
        quizTimer = new CountDownTimer(timeLeftInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeftInMillis = millisUntilFinished;
                updateCountDownText();
            }

            @Override
            public void onFinish() {
                timerRunning = false;
                submitQuiz(); // Auto-submit when time runs out
                Toast.makeText(QuizActivity.this, "Time's Up!", Toast.LENGTH_LONG).show();
            }
        }.start();
        timerRunning = true;
    }

    private void updateCountDownText() {
        int minutes = (int) (timeLeftInMillis / 1000) / 60;
        int seconds = (int) (timeLeftInMillis / 1000) % 60;
        String timeFormatted = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds);
        timerTextView.setText(timeFormatted);
    }

    private void submitQuiz() {
        if (quizTimer != null) {
            quizTimer.cancel(); // Stop the timer
            timerRunning = false;
        }

        int score = 0;
        // NEW: Clear answeredQuestionIds for this submission, then repopulate
        answeredQuestionIds.clear();

        for (int i = 0; i < questionList.size(); i++) {
            QuestionItem question = questionList.get(i);
            RadioGroup radioGroup = (RadioGroup) questionsContainer.findViewWithTag(i);

            if (radioGroup != null) {
                int selectedId = radioGroup.getCheckedRadioButtonId();
                if (selectedId != -1) { // An option was selected
                    RadioButton selectedRadioButton = findViewById(selectedId);
                    int selectedOptionIndex = radioGroup.indexOfChild(selectedRadioButton) + 1; // 1-based index

                    if (selectedOptionIndex == question.getCorrectOption()) {
                        score++;
                        // Highlight correct user answers in green
                        selectedRadioButton.setBackgroundColor(getResources().getColor(android.R.color.holo_green_light));
                    } else {
                        // Highlight incorrect user answers in red
                        selectedRadioButton.setBackgroundColor(getResources().getColor(android.R.color.holo_red_light));
                        // Also show the correct answer
                        ((RadioButton) radioGroup.getChildAt(question.getCorrectOption() - 1))
                                .setBackgroundColor(getResources().getColor(android.R.color.holo_green_light));
                    }
                } else {
                    // If no option selected, still show the correct answer
                    ((RadioButton) radioGroup.getChildAt(question.getCorrectOption() - 1))
                            .setBackgroundColor(getResources().getColor(android.R.color.holo_green_light));
                }

                // NEW: Add the ID of the question to the list of answered questions for this session
                answeredQuestionIds.add(question.getId());


                // Disable all radio buttons after submission
                for (int j = 0; j < radioGroup.getChildCount(); j++) {
                    radioGroup.getChildAt(j).setEnabled(false);
                }
            }
        }

        // NEW: Record all questions answered in this session to the database
        dbHelper.recordAnsweredQuestions(username, answeredQuestionIds);

        // Save score to database (this line was already good)
        dbHelper.addScore(username, score);

        // Display results
        Toast.makeText(this, "Quiz Finished! Your Score: " + score + "/" + questionList.size(), Toast.LENGTH_LONG).show();
        // You might want a more prominent display for the score later

        submitButton.setVisibility(View.GONE);
        viewScoreboardButton.setVisibility(View.VISIBLE);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (quizTimer != null) {
            quizTimer.cancel();
        }
        dbHelper.close(); // Close the database connection when activity is destroyed
    }
}