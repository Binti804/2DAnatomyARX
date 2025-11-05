package com.example.a2danatomyarx;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    private EditText usernameEditText;
    private Button submitButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register); // Make sure this layout file is created

        usernameEditText = findViewById(R.id.usernameEditText); // ID from layout
        submitButton = findViewById(R.id.submitButton); // ID from layout

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = usernameEditText.getText().toString().trim();

                if (TextUtils.isEmpty(username)) {
                    Toast.makeText(RegisterActivity.this, "Please enter your username", Toast.LENGTH_SHORT).show();
                } else {
                    // Navigate to QuizActivity and pass the username
                    Intent intent = new Intent(RegisterActivity.this, QuizActivity.class);
                    intent.putExtra("USERNAME", username); // Pass username to QuizActivity
                    startActivity(intent);
                    finish(); // Optional: Close RegistrationActivity so user can't go back with back button
                }
            }
        });
    }
}