package com.example.a2danatomyarx; // <--- THIS LINE IS CRUCIAL AND WAS MISSING OR INCORRECT

import android.content.Context; // Make sure this is imported if used (e.g., in `new TextView(this)`)
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.util.TypedValue; // For converting DP/SP to pixels

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NotesActivity extends AppCompatActivity {

    private LinearLayout notesContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes); // Make sure you have activity_notes.xml

        notesContainer = findViewById(R.id.notesContainer); // This ID needs to be in activity_notes.xml


        TextView notesActivityTitle = findViewById(R.id.notesActivityTitle); // Assuming you add this ID
        if (notesActivityTitle != null) {
            notesActivityTitle.setText("Your Saved Notes");
        }

        loadAllNotes();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadAllNotes(); // Reload notes in case they were updated in BodyPartDetailActivity
    }

    private void loadAllNotes() {
        notesContainer.removeAllViews(); // Clear existing views

        File filesDir = getFilesDir(); // Get the app's internal storage directory
        File[] allFiles = filesDir.listFiles(); // List all files in the directory

        List<NoteEntry> noteEntries = new ArrayList<>();

        if (allFiles != null) {
            for (File file : allFiles) {
                String fileName = file.getName();
                // Check if the file is a note file (ends with _note.txt)
                if (fileName.endsWith("_note.txt")) {
                    String bodyPartName = fileName.replace("_note.txt", "").replace("_", " ");
                    String noteContent = readNoteFromFile(file);

                    if (!noteContent.isEmpty()) {
                        noteEntries.add(new NoteEntry(bodyPartName, noteContent));
                    }
                }
            }
        }

        if (noteEntries.isEmpty()) {
            TextView noNotesText = new TextView(this);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            params.setMargins(0, (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 16, getResources().getDisplayMetrics()), 0, 0); // Add top margin
            noNotesText.setLayoutParams(params);
            noNotesText.setText(R.string.no_notes_saved_yet); // Make sure to add this string to strings.xml
            noNotesText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18);
            noNotesText.setPadding(16, 16, 16, 16);
            noNotesText.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
            notesContainer.addView(noNotesText);
        } else {
            // Sort notes alphabetically by body part name
            Collections.sort(noteEntries, (n1, n2) -> n1.bodyPartName.compareToIgnoreCase(n2.bodyPartName));

            for (final NoteEntry entry : noteEntries) {
                // Create a container for each note (Body Part Name + Note Content)
                LinearLayout noteItemContainer = new LinearLayout(this);
                noteItemContainer.setOrientation(LinearLayout.VERTICAL);
                LinearLayout.LayoutParams containerParams = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);
                containerParams.setMargins(0, 0, 0, (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 12, getResources().getDisplayMetrics()));
                noteItemContainer.setLayoutParams(containerParams);
                noteItemContainer.setBackgroundResource(R.drawable.rounded_border); // Apply border

                // TextView for Body Part Name
                TextView bodyPartNameTv = new TextView(this);
                bodyPartNameTv.setText(entry.bodyPartName);
                bodyPartNameTv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
                bodyPartNameTv.setTypeface(bodyPartNameTv.getTypeface(), android.graphics.Typeface.BOLD);
                bodyPartNameTv.setPadding(16, 16, 16, 8);
                noteItemContainer.addView(bodyPartNameTv);

                // TextView for Note Content
                TextView noteContentTv = new TextView(this);
                noteContentTv.setText(entry.noteContent);
                noteContentTv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
                noteContentTv.setPadding(16, 0, 16, 16);
                noteItemContainer.addView(noteContentTv);

                // Make the whole note item clickable to go back to detail page
                noteItemContainer.setClickable(true);
                noteItemContainer.setFocusable(true);
                noteItemContainer.setOnClickListener(v -> {
                    Intent detailIntent = new Intent(NotesActivity.this, BodyPartDetailActivity.class);
                    detailIntent.putExtra("BODY_PART_NAME", entry.bodyPartName);
                    startActivity(detailIntent);
                });

                notesContainer.addView(noteItemContainer);
            }
        }
    }

    // Helper method to read the content of a file
    private String readNoteFromFile(File file) {
        StringBuilder stringBuilder = new StringBuilder();
        try (FileInputStream fis = new FileInputStream(file);
             InputStreamReader isr = new InputStreamReader(fis);
             BufferedReader br = new BufferedReader(isr)) {
            String line;
            while ((line = br.readLine()) != null) {
                stringBuilder.append(line).append("\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Error reading note from file: " + file.getName(), Toast.LENGTH_SHORT).show();
        }
        return stringBuilder.toString().trim();
    }

    // Helper class to store note data
    private static class NoteEntry {
        String bodyPartName;
        String noteContent;

        NoteEntry(String bodyPartName, String noteContent) {
            this.bodyPartName = bodyPartName;
            this.noteContent = noteContent;
        }
    }
}