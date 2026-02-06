package com.example.nomadsoul.Modal; // Adjust package

import java.util.List;

public class Journey {
    private String dateTime;
    private List<String> imageUrls; // For the 5 images
    private String title;
    private String location;
    private String likesCount; // e.g., "+350 Others Love"
    private int commentsCount;
    private List<String> tags; // e.g., "CANYON", "USA"

    public Journey(String dateTime, List<String> imageUrls, String title, String location, String likesCount, int commentsCount, List<String> tags) {
        this.dateTime = dateTime;
        this.imageUrls = imageUrls;
        this.title = title;
        this.location = location;
        this.likesCount = likesCount;
        this.commentsCount = commentsCount;
        this.tags = tags;
    }

    public String getDateTime() { return dateTime; }
    public List<String> getImageUrls() { return imageUrls; }
    public String getTitle() { return title; }
    public String getLocation() { return location; }
    public String getLikesCount() { return likesCount; }
    public int getCommentsCount() { return commentsCount; }
    public List<String> getTags() { return tags; }
}