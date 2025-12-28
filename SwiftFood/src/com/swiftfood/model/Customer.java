package com.swiftfood.model;

public class Customer extends Person {

    private String customerId;

    public Customer(String customerId, String name, long contact, String address) {
        super(name, contact, address);
        this.customerId = customerId;
    }

    public Customer(String name, long contact, String address) {
        super(name, contact, address);
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    @Override
    public void displayDetails() {
        System.out.println("\nCustomer Details");
        System.out.println("----------------");
        System.out.println("Customer ID : " + customerId);
        System.out.println("Name        : " + name);
        System.out.println("Contact     : " + contactNumber);
        System.out.println("Address     : " + address);
    }
}
