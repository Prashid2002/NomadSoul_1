package com.example.nomadsoul.Modal;

// AdventureModel.java
public class AdventureModel {
    private String title;
    private String location;
    private String price;
    private int image;

    public AdventureModel(String title, String location, String price, int image) {
        this.title = title;
        this.location = location;
        this.price = price;
        this.image = image;
    }

    public String getTitle() { return title; }
    public String getLocation() { return location; }
    public String getPrice() { return price; }
    public int getImage() { return image; }
}
