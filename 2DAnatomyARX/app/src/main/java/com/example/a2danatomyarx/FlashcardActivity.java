package com.example.a2danatomyarx;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import android.util.Log;


public class FlashcardActivity extends AppCompatActivity {

    private TextView flashcardText, progressText, progressFraction;
    private ImageView learnedIcon;
    private ProgressBar learnedProgressBar;
    private Button prevButton, nextButton, flipButton, markLearnedButton;

    private FlashcardDatabaseHelper dbHelper;
    private ArrayList<Flashcard> flashcards;
    private int currentIndex = 0;
    private boolean showingTerm = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flashcard);

        flashcardText = findViewById(R.id.flashcardText);
        progressText = findViewById(R.id.progressText);
        progressFraction = findViewById(R.id.progressFraction);
        learnedIcon = findViewById(R.id.learnedIcon);
        learnedProgressBar = findViewById(R.id.learnedProgressBar);
        prevButton = findViewById(R.id.prevButton);
        nextButton = findViewById(R.id.nextButton);
        flipButton = findViewById(R.id.flipButton);
        markLearnedButton = findViewById(R.id.markLearnedButton);

        dbHelper = new FlashcardDatabaseHelper(this);
        flashcards = loadFlashcards();

        learnedProgressBar.setMax(flashcards.size());
        updateProgressBar();

        if (!flashcards.isEmpty()) {
            displayFlashcard();
        } else {
            flashcardText.setText("No flashcards found.");
        }

        flipButton.setOnClickListener(v -> {
            showingTerm = !showingTerm;
            displayFlashcard();
        });

        prevButton.setOnClickListener(v -> {
            if (currentIndex > 0) {
                currentIndex--;
                showingTerm = true;
                displayFlashcard();
            } else {
                Toast.makeText(this, "This is the first card.", Toast.LENGTH_SHORT).show();
            }
        });

        nextButton.setOnClickListener(v -> {
            if (currentIndex < flashcards.size() - 1) {
                currentIndex++;
                showingTerm = true;
                displayFlashcard();
            } else {
                Toast.makeText(this, "This is the last card.", Toast.LENGTH_SHORT).show();
            }
        });

        markLearnedButton.setOnClickListener(v -> {
            Flashcard current = flashcards.get(currentIndex);
            if (!current.isLearned) {
                boolean success = dbHelper.markFlashcardAsLearned(current.id, true);
                if (success) {
                    current.isLearned = true;
                    learnedIcon.setVisibility(View.VISIBLE);
                    Toast.makeText(this, "Marked as learned ❤️", Toast.LENGTH_SHORT).show();
                    updateProgressBar();
                    Log.d("FlashcardActivity", "Flashcard " + currentIndex + " is learned: " + flashcards.get(currentIndex).isLearned);

                } else {
                    Toast.makeText(this, "Error updating card", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void updateProgressBar() {
        int learnedCount = 0;
        for (Flashcard f : flashcards) {
            if (f.isLearned) learnedCount++;
        }
        learnedProgressBar.setProgress(learnedCount);
        progressText.setText(learnedCount + " of " + flashcards.size() + " learned");
        progressFraction.setText(learnedCount + " / " + flashcards.size());
    }

    private ArrayList<Flashcard> loadFlashcards() {
        ArrayList<Flashcard> list = new ArrayList<>();
        Cursor cursor = dbHelper.getAllFlashcards();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                long id = cursor.getLong(cursor.getColumnIndexOrThrow("_id"));
                String term = cursor.getString(cursor.getColumnIndexOrThrow("term"));
                String definition = cursor.getString(cursor.getColumnIndexOrThrow("definition"));
                boolean isLearned = cursor.getInt(cursor.getColumnIndexOrThrow("is_learned")) == 1;
                list.add(new Flashcard(id, term, definition, isLearned));
            } while (cursor.moveToNext());
            cursor.close();
        }

        return list;
    }

    private void displayFlashcard() {
        Flashcard flashcard = flashcards.get(currentIndex);
        flashcardText.setText(showingTerm ? flashcard.term : flashcard.definition);
        learnedIcon.setVisibility(flashcard.isLearned ? View.VISIBLE : View.GONE);
    }

    private static class Flashcard {
        long id;
        String term;
        String definition;
        boolean isLearned;

        Flashcard(long id, String term, String definition, boolean isLearned) {
            this.id = id;
            this.term = term;
            this.definition = definition;
            this.isLearned = isLearned;
        }
    }
}
