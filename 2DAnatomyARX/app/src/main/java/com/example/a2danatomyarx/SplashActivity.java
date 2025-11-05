package com.example.a2danatomyarx;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash); // We will create this layout shortly

        // Set a delay of 2 seconds before navigating to the login page
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Intent to navigate to LoginActivity
                Intent intent = new Intent(SplashActivity.this, Login.class); // Change this to your login activity class name if different
                startActivity(intent);
                finish(); // Close the splash screen so it doesn't stay in the backstack
            }
        }, 2000); // 2000 milliseconds = 2 seconds
    }
}
