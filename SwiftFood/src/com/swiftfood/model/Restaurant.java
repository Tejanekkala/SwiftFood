package com.swiftfood.model;

public class Restaurant {

    private String restaurantName;
    private long restaurantContact;
    private String restaurantAddress;
    private float rating;

    public Restaurant(String restaurantName, float rating, long restaurantContact, String restaurantAddress) {
        this.restaurantName = restaurantName;
        this.rating = rating;
        this.restaurantContact = restaurantContact;
        this.restaurantAddress = restaurantAddress;
    }

    public void displayRestaurantDetails() {
        System.out.println("\nRestaurant Details");
        System.out.println("------------------");
        System.out.println("Name    : " + restaurantName);
        System.out.println("Rating  : " + rating);
        System.out.println("Contact : " + restaurantContact);
        System.out.println("Address : " + restaurantAddress);
    }
}
