package com.example.a2danatomyarx;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.VideoViewHolder> {

    private List<VideoItem> videoList;
    private Context context;

    // Constructor to pass the list of video items and context
    public VideoAdapter(Context context, List<VideoItem> videoList) {
        this.context = context;
        this.videoList = videoList;
    }

    @NonNull
    @Override
    public VideoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the item_video.xml layout for each list item
        View view = LayoutInflater.from(context).inflate(R.layout.item_video, parent, false);
        return new VideoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VideoViewHolder holder, int position) {
        // Get the VideoItem at the current position
        VideoItem currentItem = videoList.get(position);

        // Set the body part name to the TextView
        holder.bodyPartNameTextView.setText(currentItem.getBodyPartName());

        // Set the YouTube link to the TextView
        holder.youtubeLinkTextView.setText(currentItem.getYoutubeLink());

        // Set an OnClickListener for the entire item view
        // This allows clicking anywhere on the item to open the link
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openYoutubeLink(currentItem.getYoutubeLink());
            }
        });

        // If you want the link text itself to be clickable, android:autoLink="web" in XML handles it.
        // But having the whole item clickable is often better UX for large touch targets.
    }

    @Override
    public int getItemCount() {
        // Return the total number of items in the list
        return videoList.size();
    }

    // Inner class to hold references to the views for each list item
    public static class VideoViewHolder extends RecyclerView.ViewHolder {
        TextView bodyPartNameTextView;
        TextView youtubeLinkTextView;

        public VideoViewHolder(@NonNull View itemView) {
            super(itemView);
            // Initialize the TextViews from item_video.xml
            bodyPartNameTextView = itemView.findViewById(R.id.textViewBodyPartName);
            youtubeLinkTextView = itemView.findViewById(R.id.textViewYoutubeLink);
        }
    }

    // Helper method to open a YouTube link
    private void openYoutubeLink(String youtubeUrl) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(youtubeUrl));
            // Try to open with YouTube app first
            intent.setPackage("com.google.android.youtube");
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
            } else {
                // If YouTube app not installed, open in a browser
                intent.setPackage(null); // Clear package to allow default browser
                context.startActivity(intent);
            }
        } catch (Exception e) {
            // Log or show a Toast if something goes wrong (e.g., malformed URL)
            e.printStackTrace();
            // Optionally show a message to the user
            // Toast.makeText(context, "Could not open video link.", Toast.LENGTH_SHORT).show();
        }
    }
}