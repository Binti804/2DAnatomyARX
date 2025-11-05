package com.example.a2danatomyarx;

public class VideoItem {
    private String bodyPartName;
    private String youtubeLink;

    public VideoItem(String bodyPartName, String youtubeLink) {
        this.bodyPartName = bodyPartName;
        this.youtubeLink = youtubeLink;
    }

    public String getBodyPartName() {
        return bodyPartName;
    }

    public String getYoutubeLink() {
        return youtubeLink;
    }
}