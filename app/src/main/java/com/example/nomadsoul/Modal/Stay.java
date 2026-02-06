package com.example.nomadsoul.Modal;

public class Stay {
    private String title;
    private String price;
    private String imageUrl;
    private float rating;
    private int reviewCount;        // ✅ Added
    private String location;        // ✅ Added
    private String distance;        // ✅ Added
    private String availability;    // ✅ Added

    // ✅ Updated Constructor
    public Stay(String title, String price, String imageUrl, float rating, int reviewCount, String location, String distance, String availability) {
        this.title = title;
        this.price = price;
        this.imageUrl = imageUrl;
        this.rating = rating;
        this.reviewCount = reviewCount;
        this.location = location;
        this.distance = distance;
        this.availability = availability;
    }

    // Getters
    public String getTitle() { return title; }
    public String getPrice() { return price; }
    public String getImageUrl() { return imageUrl; }
    public float getRating() { return rating; }
    public int getReviewCount() { return reviewCount; }     // ✅ Added
    public String getLocation() { return location; }       // ✅ Added
    public String getDistance() { return distance; }       // ✅ Added
    public String getAvailability() { return availability; } // ✅ Added
}