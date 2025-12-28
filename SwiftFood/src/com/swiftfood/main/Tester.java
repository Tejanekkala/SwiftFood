package com.swiftfood.main;
import com.swiftfood.model.*;
import java.util.Scanner;

public class Tester {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Customer customer = null;
        Food food = null;
        Order order = null;

        int choice;

        do {
            System.out.println("\n====== SWIFTFOOD MENU ======");
            System.out.println("1. Register Customer");
            System.out.println("2. View Food Details");
            System.out.println("3. Place Order");
            System.out.println("4. View Order Details");
            System.out.println("5. View Restaurant Details");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // buffer clear

            switch (choice) {

                case 1:
                    System.out.print("Enter Customer ID: ");
                    String cid = sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Contact Number: ");
                    long contact = sc.nextLong();
                    sc.nextLine();

                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();

                    customer = new Customer(cid, name, contact, address);
                    System.out.println("✅ Customer registered successfully!");
                    break;

                case 2:
                    food = new Food(
                            "Paneer Butter Masala",
                            "Indian",
                            "Vegetarian",
                            25,
                            180.50
                    );
                    food.displayFoodDetails();
                    break;

                case 3:
                    if (food == null) {
                        System.out.println("⚠ Please view food details first.");
                        break;
                    }

                    System.out.print("Enter Order ID: ");
                    int orderId = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    order = new Order(orderId, food, quantity);
                    System.out.println("✅ Order placed successfully!");
                    break;

                case 4:
                    if (order == null) {
                        System.out.println("⚠ No order placed yet.");
                    } else {
                        order.displayOrderDetails();
                    }
                    break;

                case 5:
                    Restaurant restaurant = new Restaurant(
                            "McDonalds",
                            4.2f,
                            9876543210L,
                            "Hyderabad"
                    );
                    restaurant.displayRestaurantDetails();
                    break;

                case 6:
                    System.out.println("Thank you for using SwiftFood 🍽");
                    break;

                default:
                    System.out.println("❌ Invalid choice. Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
