package com.sneakerlab.model;

public abstract class Sneaker implements SneakerComponent {

    private String brand;
    private String model;
    private String size;
    private String colour;
    private double basePrice;

    public Sneaker(
            String brand,
            String model,
            String size,
            String colour,
            double basePrice) {

        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand can not be empty.");
        }

        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model can not be empty.");
        }

        if (size == null || size.isBlank()) {
            throw new IllegalArgumentException("Size can not be empty.");
        }

        if (colour == null || colour.isBlank()) {
            throw new IllegalArgumentException("Colour can not be empty.");
        }

        if (basePrice <= 0 || Double.isNaN(basePrice) || Double.isInfinite(basePrice)) {
            throw new IllegalArgumentException("Base price must be a valid positive number.");
        }

        this.brand = brand.trim();
        this.model = model.trim();
        this.size = size.trim();
        this.colour = colour.trim();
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

    @Override
    public double getPrice() {
        return basePrice;
    }

    public void setSize(String size) {
        if (size == null || size.isBlank()) {
            throw new IllegalArgumentException("Size can not be empty.");
        }

        this.size = size.trim();
    }

    public void setColour(String colour) {
        if (colour == null || colour.isBlank()) {
            throw new IllegalArgumentException("Colour can not be empty.");
        }

        this.colour = colour.trim();
    }

    public abstract String getSneakerType();

    public abstract String getDescription();
}
