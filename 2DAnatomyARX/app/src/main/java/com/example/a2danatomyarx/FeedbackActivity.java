package com.example.a2danatomyarx;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth; // ADDED: Import for FirebaseAuth
import com.google.firebase.auth.FirebaseUser; // ADDED: Import for FirebaseUser

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

import java.io.IOException;

public class FeedbackActivity extends AppCompatActivity {

    private EditText feedbackEditText;
    private Button submitFeedbackButton;
    private ProgressBar feedbackProgressBar;

    private FirebaseAuth auth; // ADDED: Declare FirebaseAuth instance

    // Your Formspree Endpoint URL
    private static final String FORMSPREE_ENDPOINT = "https://formspree.io/f/xnnvwrgk";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedback);

        auth = FirebaseAuth.getInstance(); // ADDED: Initialize FirebaseAuth instance

        feedbackEditText = findViewById(R.id.feedbackEditText);
        submitFeedbackButton = findViewById(R.id.submitFeedbackButton);
        feedbackProgressBar = findViewById(R.id.feedbackProgressBar);

        submitFeedbackButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendFeedback();
            }
        });
    }

    private void sendFeedback() {
        String feedbackMessage = feedbackEditText.getText().toString().trim();

        if (feedbackMessage.isEmpty()) {
            Toast.makeText(this, "Feedback cannot be empty.", Toast.LENGTH_SHORT).show();
            return;
        }

        // ADDED START: Get current user's email from Firebase
        FirebaseUser currentUser = auth.getCurrentUser();
        String userEmail = "Anonymous (Not Logged In or Email Not Available)"; // Default value

        if (currentUser != null && currentUser.getEmail() != null) {
            userEmail = currentUser.getEmail();
        }
        // ADDED END

        // Show progress bar and disable button
        feedbackProgressBar.setVisibility(View.VISIBLE);
        submitFeedbackButton.setEnabled(false);

        OkHttpClient client = new OkHttpClient();

        // Formspree expects data as URL-encoded form data
        RequestBody formBody = new FormBody.Builder()
                .add("message", feedbackMessage)
                .add("user_email", userEmail) // ADDED: Send user's email along with the message
                .build();

        Request request = new Request.Builder()
                .url(FORMSPREE_ENDPOINT)
                .post(formBody)
                .build();

        // Execute the request asynchronously
        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                // This callback runs on a background thread. Update UI on the main thread.
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(FeedbackActivity.this, "Failed to send feedback: " + e.getMessage(), Toast.LENGTH_LONG).show();
                        feedbackProgressBar.setVisibility(View.GONE);
                        submitFeedbackButton.setEnabled(true);
                    }
                });
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                // This callback runs on a background thread. Update UI on the main thread.
                final String responseBody = response.body().string(); // Get the response body
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (response.isSuccessful()) { // Check if the HTTP response indicates success (e.g., 200 OK)
                            Toast.makeText(FeedbackActivity.this, "Feedback sent successfully!", Toast.LENGTH_SHORT).show();
                            feedbackEditText.setText(""); // Clear the text field
                            finish(); // Optionally close the activity after successful submission
                        } else {
                            // If the response was not successful, show error code and body
                            Toast.makeText(FeedbackActivity.this, "Failed to send feedback: " + response.code() + " " + responseBody, Toast.LENGTH_LONG).show();
                        }
                        feedbackProgressBar.setVisibility(View.GONE);
                        submitFeedbackButton.setEnabled(true);
                    }
                });
            }
        });
    }
}