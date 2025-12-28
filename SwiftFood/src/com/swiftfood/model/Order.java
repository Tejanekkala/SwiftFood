package com.swiftfood.model;
import com.swiftfood.service.*;

public class Order implements Billable {

    private int orderId;
    private Food food;
    private int quantity;
    private String status;

    public Order(int orderId, Food food, int quantity) {
        this.orderId = orderId;
        this.food = food;
        this.quantity = quantity;
        this.status = "Ordered";
    }

    @Override
    public double calculateTotalPrice() {
        return food.getUnitPrice() * quantity * 1.05; // 5% tax
    }

    public void displayOrderDetails() {
        System.out.println("\nOrder Details");
        System.out.println("-------------");
        System.out.println("Order ID : " + orderId);
        System.out.println("Quantity : " + quantity);
        System.out.println("Status   : " + status);
        System.out.println("Total    : " + calculateTotalPrice());
    }
}
