package com.sneakerlab.customization;

import com.sneakerlab.model.SneakerComponent;

public class PremiumLaces extends SneakerDecorator {

    private static final double ADDITIONAL_COST = 10.0;

    public PremiumLaces(SneakerComponent sneaker) {
        super(sneaker);
    }

    @Override
    public double getPrice() {
        return super.getPrice() + ADDITIONAL_COST;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " Premium laces added.";
    }
}