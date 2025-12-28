package com.swiftfood.model;

public abstract class Person {
    protected String name;
    protected long contactNumber;
    protected String address;

    public Person(String name, long contactNumber, String address) {
        this.name = name;
        this.contactNumber = contactNumber;
        this.address = address;
    }

    public abstract void displayDetails();
}
