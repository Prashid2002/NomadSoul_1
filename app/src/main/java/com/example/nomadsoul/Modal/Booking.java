package com.example.nomadsoul.Modal;

public class Booking {
    private String title;
    private String date; // Can be a single date or range
    private String time; // Optional, for activities
    private String location;
    private String price;
    private String imageUrl;
    private BookingType type; // Enum for Homestay, Rafting, etc.

    public enum BookingType {
        HOMESTAY, RAFTING, OTHER
    }

    // Constructor for Homestay (without time)
    public Booking(String title, String date, String location, String price, String imageUrl, BookingType type) {
        this(title, date, null, location, price, imageUrl, type);
    }

    // Constructor for Activities (with time)
    public Booking(String title, String date, String time, String location, String price, String imageUrl, BookingType type) {
        this.title = title;
        this.date = date;
        this.time = time;
        this.location = location;
        this.price = price;
        this.imageUrl = imageUrl;
        this.type = type;
    }

    // Getters
    public String getTitle() { return title; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getLocation() { return location; }
    public String getPrice() { return price; }
    public String getImageUrl() { return imageUrl; }
    public BookingType getType() { return type; }
}