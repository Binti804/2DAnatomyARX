package com.example.a2danatomyarx;

import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue; // Import TypedValue for explicit unit specification
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast; // Added import for Toast
import androidx.appcompat.app.AppCompatActivity;

import java.util.HashSet;
import java.util.Set;

public class BookmarksActivity extends AppCompatActivity {

    private static final String BOOKMARKS_PREFS = "BookmarksPrefs";
    private static final String BOOKMARKS_KEY = "bookmarks";
    private LinearLayout bookmarksContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bookmarks);

        bookmarksContainer = findViewById(R.id.bookmarksContainer);
        loadBookmarks();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadBookmarks(); // Refresh bookmarks in case they were changed in BodyPartDetailActivity
    }

    private void loadBookmarks() {
        bookmarksContainer.removeAllViews(); // Clear existing views before reloading

        android.content.SharedPreferences prefs = getSharedPreferences(BOOKMARKS_PREFS, MODE_PRIVATE);
        Set<String> bookmarks = prefs.getStringSet(BOOKMARKS_KEY, new HashSet<>());

        if (bookmarks.isEmpty()) {
            TextView noBookmarksText = new TextView(this);
            noBookmarksText.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT));
            // Corrected setText and setTextSize
            noBookmarksText.setText(R.string.no_bookmarks_saved_yet); // Using string resource
            noBookmarksText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18); // Correct way to set SP unit
            noBookmarksText.setPadding(16, 16, 16, 16);
            noBookmarksText.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
            bookmarksContainer.addView(noBookmarksText);
        } else {
            for (final String bodyPartName : bookmarks) {
                TextView bookmarkItem = new TextView(this);
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);
                params.setMargins(0, 0, 0, (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 8, getResources().getDisplayMetrics())); // Convert 8dp to pixels
                bookmarkItem.setLayoutParams(params);
                bookmarkItem.setText(bodyPartName);
                bookmarkItem.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18); // Correct way to set SP unit
                bookmarkItem.setPadding(16, 16, 16, 16);
                bookmarkItem.setBackgroundResource(R.drawable.rounded_border); // Use your border drawable
                bookmarkItem.setClickable(true);
                bookmarkItem.setFocusable(true);
                // Replaced with lambda
                bookmarkItem.setOnClickListener(v -> {
                    // Navigate back to BodyPartDetailActivity with the selected body part
                    Intent detailIntent = new Intent(BookmarksActivity.this, BodyPartDetailActivity.class);
                    detailIntent.putExtra("BODY_PART_NAME", bodyPartName);
                    startActivity(detailIntent);
                });
                bookmarksContainer.addView(bookmarkItem);
            }
        }
    }
}