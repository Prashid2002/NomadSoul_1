//package com.example.vendordashboard;
//
//public class Listing {
//    private final String title;
//    private final String location;
//    private final String status;
//    private final float rating;
//    private final int reviewCount;
//    private final int imageResId;
//
//    public Listing(String title, String location, String status, float rating, int reviewCount, int imageResId) {
//        this.title = title;
//        this.location = location;
//        this.status = status;
//        this.rating = rating;
//        this.reviewCount = reviewCount;
//        this.imageResId = imageResId;
//    }
//
//    // Getters
//    public String getTitle() { return title; }
//    public String getLocation() { return location; }
//    public String getStatus() { return status; }
//    public float getRating() { return rating; }
//    public int getReviewCount() { return reviewCount; }
//    public int getImageResId() { return imageResId; }
//}


package com.example.vendordashboard;

import java.util.List;

public class Listing {
    private String id;
    private String title;
    private String location;
    private String status;
    private double price;
    private List<String> imageUrls;
    private String type; // "properties" or "activities" (useful for delete/edit logic later)

    public Listing() { } // Empty constructor needed for Firebase

    public Listing(String id, String title, String location, String status, double price, List<String> imageUrls, String type) {
        this.id = id;
        this.title = title;
        this.location = location;
        this.status = status;
        this.price = price;
        this.imageUrls = imageUrls;
        this.type = type;
    }

    // Getters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getLocation() { return location; }
    public String getStatus() { return status; }
    public double getPrice() { return price; }
    public List<String> getImageUrls() { return imageUrls; }
    public String getType() { return type; }
}