package com.example.a2danatomyarx;

public class ScoreItem {
    private int id;
    private String username;
    private int score;
    private String timestamp; // To store the date/time the score was recorded

    public ScoreItem(int id, String username, int score, String timestamp) {
        this.id = id;
        this.username = username;
        this.score = score;
        this.timestamp = timestamp;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public int getScore() {
        return score;
    }

    public String getTimestamp() {
        return timestamp;
    }
}