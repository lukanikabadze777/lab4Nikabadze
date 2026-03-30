/**
 * Project: Lab 4 - Pizza Messaging System
 * Purpose Details: Represents a Pizza object used for sending and receiving data
 * Course: (Your Course Here)
 * Author: (Your Name)
 * Date Developed: 2026-03-30
 * Last Date Changed: 2026-03-30
 * Rev: 1.0
 */
package com.lab4;

public class Pizza {

    /**
     * The ID of the pizza
     */
    private int id;

    /**
     * The name of the pizza
     */
    private String name;

    /**
     * The size of the pizza
     */
    private String size;

    /**
     * The price of the pizza
     */
    private double price;

    /**
     * Constructor to create a Pizza object with all fields
     */
    public Pizza(int id, String name, String size, double price) {
        this.id = id;
        this.name = name;
        this.size = size;
        this.price = price;
    }

    /**
     * Default constructor (required for JSON deserialization)
     */
    public Pizza() {}

    /**
     * Gets the pizza ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the pizza ID
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets the pizza name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the pizza name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the pizza size
     */
    public String getSize() {
        return size;
    }

    /**
     * Sets the pizza size
     */
    public void setSize(String size) {
        this.size = size;
    }

    /**
     * Gets the pizza price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the pizza price
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Returns the pizza as a string
     */
    @Override
    public String toString() {
        return "Pizza{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", size='" + size + '\'' +
                ", price=" + price +
                '}';
    }

}
