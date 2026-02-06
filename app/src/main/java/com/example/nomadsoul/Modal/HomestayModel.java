package com.example.nomadsoul.Modal;
// HomestayModel.java
public class HomestayModel {
    private String title;
    private String rating;
    private String price;
    private int image;

    public HomestayModel(String title, String rating, String price, int image) {
        this.title = title;
        this.rating = rating;
        this.price = price;
        this.image = image;
    }

    public String getTitle() { return title; }
    public String getRating() { return rating; }
    public String getPrice() { return price; }
    public int getImage() { return image; }
}

