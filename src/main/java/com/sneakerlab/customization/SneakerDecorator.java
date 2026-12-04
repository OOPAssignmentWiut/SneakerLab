package com.sneakerlab.customization;

import com.sneakerlab.model.SneakerComponent;

public abstract class SneakerDecorator implements SneakerComponent {

    protected SneakerComponent sneaker;

    public SneakerDecorator(SneakerComponent sneaker) {
        if (sneaker == null) {
            throw new IllegalArgumentException("Sneaker cannot be null.");
        }

        this.sneaker = sneaker;
    }

    @Override
    public double getPrice() {
        return sneaker.getPrice();
    }

    @Override
    public String getDescription() {
        return sneaker.getDescription();
    }

    @Override
    public String getSneakerType() {
        return sneaker.getSneakerType();
    }
}