package com.sneakerlab.customization;

import com.sneakerlab.model.SneakerComponent;

public class WaterproofCoating extends SneakerDecorator {

    private static final double ADDITIONAL_COST = 20.0;

    public WaterproofCoating(SneakerComponent sneaker) {
        super(sneaker);
    }

    @Override
    public double getPrice() {
        return super.getPrice() + ADDITIONAL_COST;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " Waterproof coating added.";
    }
}