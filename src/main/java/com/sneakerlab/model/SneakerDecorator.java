package com.sneakerlab.model;

public abstract class SneakerDecorator implements SneakerComponent {

    protected SneakerComponent sneaker;

    public SneakerDecorator(SneakerComponent sneaker) {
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