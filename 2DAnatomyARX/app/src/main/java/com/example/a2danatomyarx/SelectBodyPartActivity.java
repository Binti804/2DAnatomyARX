package com.example.a2danatomyarx;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class SelectBodyPartActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_body_part);

        // Buttons for each body part
        Button btnBrain = findViewById(R.id.btnBrain);
        Button btnFace = findViewById(R.id.btnFace);
        Button btnHand = findViewById(R.id.btnHand);
        Button btnHeart = findViewById(R.id.btnHeart);
        Button btnEye = findViewById(R.id.btnEye);
        Button btnNose = findViewById(R.id.btnNose);
        Button btnEar = findViewById(R.id.btnEar);
        Button btnLungs = findViewById(R.id.btnLungs);



        // Set listeners for each button
        btnBrain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open BrainDetailActivity
                openBodyPartDetail("Brain");
            }
        });

        btnFace.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open FaceDetailActivity
                openBodyPartDetail("Face");
            }
        });

        btnHand.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open HandDetailActivity
                openBodyPartDetail("Hand");
            }
        });

        btnHeart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open HeartDetailActivity
                openBodyPartDetail("Heart");
            }
        });

        btnEye.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open HeartDetailActivity
                openBodyPartDetail("Eye");
            }
        });

        btnNose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open HeartDetailActivity
                openBodyPartDetail("Nose");
            }
        });

        btnEar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open HeartDetailActivity
                openBodyPartDetail("Ear");
            }
        });

        btnLungs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open HeartDetailActivity
                openBodyPartDetail("Lungs");
            }
        });
    }

    // Method to open the detail page for the selected body part
    private void openBodyPartDetail(String bodyPartName) {
        Intent intent = new Intent(SelectBodyPartActivity.this, BodyPartDetailActivity.class);
        intent.putExtra("BODY_PART_NAME", bodyPartName); // Pass body part name to detail activity
        startActivity(intent);
    }
}
