package com.example.sakta.ui.catalog;

public class Product {
    private long id;
    private String title;
    private String category;
    private String description;
    private int oldPrice;
    private int newPrice;
    private int discountPercent;
    private int imageResId;
    private double distanceKm;
    private String pickupUntil;
    private float rating;
    private boolean availableToday;
    private int weightGrams;

    public Product(long id, String title, String category, String description,
                   int oldPrice, int newPrice, int discountPercent, int imageResId,
                   double distanceKm, String pickupUntil, float rating, boolean availableToday, int weightGrams) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.description = description;
        this.oldPrice = oldPrice;
        this.newPrice = newPrice;
        this.discountPercent = discountPercent;
        this.imageResId = imageResId;
        this.distanceKm = distanceKm;
        this.pickupUntil = pickupUntil;
        this.rating = rating;
        this.availableToday = availableToday;
        this.weightGrams = weightGrams;
    }

    public Product(long id, String title, String description,
                   int oldPrice, int newPrice, int discountPercent, int imageResId) {
        this(id, title, "Выпечка", description, oldPrice, newPrice, discountPercent, imageResId, 1.2, "До 20:00", 4.5f, true, 300);
    }

    public long getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public int getOldPrice() { return oldPrice; }
    public int getNewPrice() { return newPrice; }
    public int getDiscountPercent() { return discountPercent; }
    public int getImageResId() { return imageResId; }
    public double getDistanceKm() { return distanceKm; }
    public String getPickupUntil() { return pickupUntil; }
    public float getRating() { return rating; }
    public boolean isAvailableToday() { return availableToday; }
    public int getWeightGrams() { return weightGrams; }

    public int getSavedMoney() { return Math.max(0, oldPrice - newPrice); }
}
