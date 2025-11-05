package com.example.a2danatomyarx;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class Login extends AppCompatActivity {
    TextInputEditText editTextEmail, editTextPassword;
    Button buttonLogin;
    FirebaseAuth auth;
    ProgressBar progressBar;
    TextView textView; // This refers to the "Click to Register" TextView

    @Override
    protected void onStart() {
        super.onStart();
        // Check if user is signed in (non-null) and update UI accordingly.
        FirebaseUser currentUser = auth.getCurrentUser();
        if (currentUser != null) {
            Intent intent = new Intent(getApplicationContext(), MainActivity.class); // Correctly redirects to MainActivity
            startActivity(intent);
            finish();
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login); // Make sure this matches your login layout XML

        auth = FirebaseAuth.getInstance(); // Initialize FirebaseAuth
        editTextEmail = findViewById(R.id.email); // Make sure ID matches your XML
        editTextPassword = findViewById(R.id.password); // Make sure ID matches your XML
        buttonLogin = findViewById(R.id.btn_login); // Make sure ID matches your XML
        progressBar = findViewById(R.id.progressBar); // Make sure ID matches your XML

        // *** CRITICAL CHECK HERE: Verify this ID in your activity_login.xml ***
        // It was 'registerNowButton' in a previous example, but you changed it to 'registerNow'.
        // Ensure your activity_login.xml has <TextView android:id="@+id/registerNow" ... />
        textView = findViewById(R.id.registerNow);

        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), Register.class);
                startActivity(intent);
                // Removed finish() here. Typically you don't finish login when going to register,
                // so user can return if they change their mind or registration fails.
            }
        });

        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                progressBar.setVisibility(View.VISIBLE); // Show progress bar
                String email, password;
                email = editTextEmail.getText().toString().trim(); // Added .trim() to remove whitespace
                password = editTextPassword.getText().toString().trim(); // Added .trim()

                if (TextUtils.isEmpty(email)) {
                    Toast.makeText(Login.this, "Enter email", Toast.LENGTH_SHORT).show();
                    progressBar.setVisibility(View.GONE); // HIDE progress bar if validation fails
                    return;
                }

                if (TextUtils.isEmpty(password)) {
                    Toast.makeText(Login.this, "Enter password", Toast.LENGTH_SHORT).show();
                    progressBar.setVisibility(View.GONE); // HIDE progress bar if validation fails
                    return;
                }

                auth.signInWithEmailAndPassword(email, password)
                        .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                progressBar.setVisibility(View.GONE); // Always hide progress bar on completion
                                if (task.isSuccessful()) {
                                    Toast.makeText(Login.this, "Login Successful", Toast.LENGTH_SHORT).show(); // Changed context to Login.this
                                    Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                                    startActivity(intent);
                                    finish(); // Finish Login activity after successful login
                                } else {
                                    // IMPROVED: Show a more specific error message from Firebase
                                    String errorMessage = "Authentication failed.";
                                    if (task.getException() != null) {
                                        errorMessage += " " + task.getException().getMessage();
                                    }
                                    Toast.makeText(Login.this, errorMessage, Toast.LENGTH_LONG).show(); // Use LENGTH_LONG for better visibility of detailed message
                                }
                            }
                        });
            }
        });
    }
}