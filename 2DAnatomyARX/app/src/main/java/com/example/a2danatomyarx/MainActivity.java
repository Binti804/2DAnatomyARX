package com.example.a2danatomyarx;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity {

    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Firebase Auth
        auth = FirebaseAuth.getInstance();

        // Find the Logout Button and set its listener
        Button logoutButton = findViewById(R.id.logoutButton);
        if (logoutButton != null) {
            logoutButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    auth.signOut();
                    Toast.makeText(MainActivity.this, "Logged Out", Toast.LENGTH_SHORT).show();

                    // Redirect to Login screen after logout
                    Intent intent = new Intent(getApplicationContext(), Login.class);
                    startActivity(intent);
                    finish(); // Close MainActivity so user can't go back without logging in
                }
            });
        }

        // Find all existing buttons
        Button selectBodyPartButton = findViewById(R.id.selectBodyPartButton);
        Button notesButton = findViewById(R.id.notesButton);
        Button bookmarkButton = findViewById(R.id.bookmarkButton);
        Button quizButton = findViewById(R.id.quizButton);
        Button flashcardsButton = findViewById(R.id.flashcardsButton);
        Button videosButton = findViewById(R.id.videosButton);

        // *** Find the NEW Feedback Button and set its listener ***
        Button feedbackButton = findViewById(R.id.feedbackButton);
        if (feedbackButton != null) {
            feedbackButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivity.this, FeedbackActivity.class);
                    startActivity(intent);
                }
            });
        }

        // Set click listeners for existing buttons
        if (selectBodyPartButton != null) { // Added null check for safety
            selectBodyPartButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivity.this, SelectBodyPartActivity.class);
                    startActivity(intent);
                }
            });
        }

        if (notesButton != null) { // Added null check for safety
            notesButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivity.this, NotesActivity.class);
                    startActivity(intent);
                }
            });
        }

        if (bookmarkButton != null) { // Added null check for safety
            bookmarkButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivity.this, BookmarksActivity.class);
                    startActivity(intent);
                }
            });
        }

        if (quizButton != null) { // Added null check for safety
            // Quiz button: Opens RegisterActivity for username input
            quizButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Launch the RegisterActivity to input username
                    Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
                    startActivity(intent);
                }
            });
        }

        if (flashcardsButton != null) {
            flashcardsButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivity.this, FlashcardActivity.class);
                    startActivity(intent);
                }
            });
        }

        if (videosButton != null) {
            videosButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivity.this, VideosActivity.class);
                    startActivity(intent);
                }
            });
        }
    }
}