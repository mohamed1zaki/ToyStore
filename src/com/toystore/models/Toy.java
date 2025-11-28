package com.toystore.models;

public class Toy {
    private String name;
    private double price;
    private String category;
    private String imagePath;

    public Toy(String name, double price, String category, String imagePath) {
        this.name = name;
        this.price = price;
        this.category = category;
        this.imagePath = imagePath;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public String getImagePath() {
        return imagePath;
    }

    @Override
    public String toString() {
        return name + " - $" + String.format("%.2f", price);
    }
}
