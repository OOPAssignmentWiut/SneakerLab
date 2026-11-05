package com.sneakerlab.model;

public class BasketballSneaker extends Sneaker {

    private CourtSurface courtSurface;
    private AnkleSupport ankleSupport;
    private TractionLevel tractionLevel;

    public BasketballSneaker(
            String brand,
            String model,
            String size,
            String colour,
            double basePrice,
            CourtSurface courtSurface,
            AnkleSupport ankleSupport,
            TractionLevel tractionLevel) {


        super(brand, model, size, colour, basePrice);


        if (courtSurface == null) {
            throw new IllegalArgumentException("Court surface cannot be null.");
        }

        if (ankleSupport == null) {
            throw new IllegalArgumentException("Ankle support cannot be null.");
        }

        if (tractionLevel == null) {
            throw new IllegalArgumentException("Traction level cannot be null.");
        }


        this.courtSurface = courtSurface;
        this.ankleSupport = ankleSupport;
        this.tractionLevel = tractionLevel;
    }


    public CourtSurface getCourtSurface() {
        return courtSurface;
    }

    public AnkleSupport getAnkleSupport() {
        return ankleSupport;
    }

    public TractionLevel getTractionLevel() {
        return tractionLevel;
    }


    @Override
    public String getSneakerType() {
        return "Basketball";
    }


    @Override
    public String getDescription() {
        return "Basketball sneaker designed for " +
                courtSurface.name().toLowerCase() +
                " courts, with " +
                ankleSupport.name().toLowerCase() +
                " ankle support and " +
                tractionLevel.name().toLowerCase() +
                " traction.";
    }
}