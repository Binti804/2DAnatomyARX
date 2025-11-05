package com.example.a2danatomyarx;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class VideosActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private VideoAdapter videoAdapter;
    private List<VideoItem> videoList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_videos);

        // Initialize RecyclerView
        recyclerView = findViewById(R.id.recyclerViewVideos);
        recyclerView.setHasFixedSize(true); // Optimization for RecyclerView performance
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Prepare your data
        videoList = new ArrayList<>();
        // Add sample video items
        videoList.add(new VideoItem("The Human Heart", "https://youtu.be/rnIUFrx0DjI?si=mOULu5DKOjTboTqn"));
        videoList.add(new VideoItem("Anatomy of the Eye", "https://youtu.be/8gRpjwmbdJQ?si=tXoM8vmCvljX3PXF"));
        videoList.add(new VideoItem("Understanding the Brain", "https://youtu.be/iomhlXlisKI?si=0TjAtJYaADgClkd5"));
        videoList.add(new VideoItem("The Digestive System", "https://youtu.be/Og5xAdC8EUI?si=7pADJtgwF_IRc1vn"));
        videoList.add(new VideoItem("Skeletal System Overview", "https://youtu.be/38MsEkhdECM?si=P4zNJ5XtiqzCR95H"));
        videoList.add(new VideoItem("How Lungs Work", "https://youtu.be/8NUxvJS-_0k?si=4O8gtUMo3HOsRcJZ"));
        videoList.add(new VideoItem("The Nervous System", "https://youtu.be/RNLceVI8jcc?si=4umT_WuTpVa9AsRV"));
        videoList.add(new VideoItem("Introduction to Muscles", "https://youtu.be/rMcg9YzNSEs?si=R02VqzIKu11j29vx"));


        // Initialize and set the adapter
        videoAdapter = new VideoAdapter(this, videoList);
        recyclerView.setAdapter(videoAdapter);
    }
}