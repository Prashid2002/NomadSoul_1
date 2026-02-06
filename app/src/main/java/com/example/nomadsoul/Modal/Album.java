package com.example.nomadsoul.Modal;

import java.util.List;

public class Album {
    private String title;
    private List<String> imageUrls; // List of image URLs for the album
    private int extraImageCount; // For the "+178" overlay

    public Album(String title, List<String> imageUrls, int extraImageCount) {
        this.title = title;
        this.imageUrls = imageUrls;
        this.extraImageCount = extraImageCount;
    }

    public String getTitle() { return title; }
    public List<String> getImageUrls() { return imageUrls; }
    public int getExtraImageCount() { return extraImageCount; }
}
