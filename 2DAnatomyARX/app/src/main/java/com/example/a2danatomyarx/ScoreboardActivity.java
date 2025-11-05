package com.example.a2danatomyarx;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ScoreboardActivity extends AppCompatActivity {

    private RecyclerView scoreboardRecyclerView;
    private ScoreAdapter scoreAdapter;
    private QuizDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scoreboard); // Make sure this layout file is created

        scoreboardRecyclerView = findViewById(R.id.scoreboardRecyclerView);
        scoreboardRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new QuizDatabaseHelper(this);

        displayScores();
    }

    private void displayScores() {
        List<ScoreItem> scoreList = dbHelper.getAllScores();

        // Sort the list by score in descending order (highest score first)
        // If two scores are equal, secondary sort by timestamp (most recent first)
        Collections.sort(scoreList, new Comparator<ScoreItem>() {
            @Override
            public int compare(ScoreItem s1, ScoreItem s2) {
                // Primary sort: score descending
                int scoreComparison = Integer.compare(s2.getScore(), s1.getScore());
                if (scoreComparison != 0) {
                    return scoreComparison;
                }
                // Secondary sort: timestamp descending (more recent score first)
                return s2.getTimestamp().compareTo(s1.getTimestamp());
            }
        });

        scoreAdapter = new ScoreAdapter(scoreList);
        scoreboardRecyclerView.setAdapter(scoreAdapter);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        dbHelper.close(); // Close the database connection
    }
}