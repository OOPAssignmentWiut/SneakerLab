package com.sneakerlab.model;

public abstract class Sneaker {

    private String brand;
    private String model;
    private String size;
    private String colour;
    private double basePrice;

    public Sneaker(String brand, String model, String size,
                   String colour, double basePrice) {
        this.brand = brand;
        this.model = model;
        this.size = size;
        this.colour = colour;
        this.basePrice = basePrice;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getSize() {
        return size;
    }

    public String getColour() {
        return colour;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public abstract String getSneakerType();

    public abstract String getDescription();

    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Type: " + getSneakerType());
        System.out.println("Size: " + size);
        System.out.println("Colour: " + colour);
        System.out.printf("Base price: $%.2f%n", basePrice);
        System.out.println("Description: " + getDescription());

        System.out.println("Adding some changes");
    }
}
