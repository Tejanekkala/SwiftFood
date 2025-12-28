package com.swiftfood.model;

public class Food {

    private String foodName;
    private String cuisine;
    private String foodType;
    private int quantityAvailable;
    private double unitPrice;

    public Food(String foodName, String cuisine, String foodType, int quantityAvailable, double unitPrice) {
        this.foodName = foodName;
        this.cuisine = cuisine;
        this.foodType = foodType;
        this.quantityAvailable = quantityAvailable;
        this.unitPrice = unitPrice;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void displayFoodDetails() {
        System.out.println("\nFood Details");
        System.out.println("------------");
        System.out.println("Name     : " + foodName);
        System.out.println("Cuisine  : " + cuisine);
        System.out.println("Type     : " + foodType);
        System.out.println("Available: " + quantityAvailable);
        System.out.println("Price    : " + unitPrice);
    }
}
