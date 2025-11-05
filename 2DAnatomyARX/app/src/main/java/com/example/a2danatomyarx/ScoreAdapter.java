package com.example.a2danatomyarx;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ScoreAdapter extends RecyclerView.Adapter<ScoreAdapter.ScoreViewHolder> {

    private List<ScoreItem> scoreList;

    public ScoreAdapter(List<ScoreItem> scoreList) {
        this.scoreList = scoreList;
    }

    @NonNull
    @Override
    public ScoreViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the item layout for each score entry
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_score, parent, false); // Make sure item_score.xml is created
        return new ScoreViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ScoreViewHolder holder, int position) {
        ScoreItem currentScore = scoreList.get(position);
        holder.usernameTextView.setText(currentScore.getUsername());
        holder.scoreTextView.setText(String.valueOf(currentScore.getScore()));
        // Optionally display timestamp or other info if desired
        // holder.timestampTextView.setText(currentScore.getTimestamp());
    }

    @Override
    public int getItemCount() {
        return scoreList.size();
    }

    public static class ScoreViewHolder extends RecyclerView.ViewHolder {
        public TextView usernameTextView;
        public TextView scoreTextView;
        // public TextView timestampTextView; // if you add it to item_score.xml

        public ScoreViewHolder(@NonNull View itemView) {
            super(itemView);
            usernameTextView = itemView.findViewById(R.id.usernameTextView); // ID from item_score.xml
            scoreTextView = itemView.findViewById(R.id.scoreTextView); // ID from item_score.xml
            // timestampTextView = itemView.findViewById(R.id.timestampTextView);
        }
    }
}