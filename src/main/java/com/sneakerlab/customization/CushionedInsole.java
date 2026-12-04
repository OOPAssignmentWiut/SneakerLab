package com.sneakerlab.customization;

import com.sneakerlab.model.SneakerComponent;

public class CushionedInsole extends SneakerDecorator {

    private static final double ADDITIONAL_COST = 15.0;

    public CushionedInsole(SneakerComponent sneaker) {
        super(sneaker);
    }

    @Override
    public double getPrice() {
        return super.getPrice() + ADDITIONAL_COST;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " Cushioned insole added.";
    }
}