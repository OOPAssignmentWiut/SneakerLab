package com.sneakerlab.model;

public class BasketballSneaker extends Sneaker {

    // Basketball-specific attributes.
    private CourtSurface courtSurface;
    private AnkleSupport ankleSupport;
    private TractionLevel tractionLevel;

    // Constructor initializes common and basketball-specific attributes.
    public BasketballSneaker(
            String brand,
            String model,
            String size,
            String colour,
            double basePrice,
            CourtSurface courtSurface,
            AnkleSupport ankleSupport,
            TractionLevel tractionLevel) {

        // Initialize the shared attributes from the parent class.
        super(brand, model, size, colour, basePrice);

        // Check that basketball-specific attributes are not null.
        if (courtSurface == null) {
            throw new IllegalArgumentException("Court surface cannot be null.");
        }

        if (ankleSupport == null) {
            throw new IllegalArgumentException("Ankle support cannot be null.");
        }

        if (tractionLevel == null) {
            throw new IllegalArgumentException("Traction level cannot be null.");
        }

        // Store the validated values.
        this.courtSurface = courtSurface;
        this.ankleSupport = ankleSupport;
        this.tractionLevel = tractionLevel;
    }

    // Getters provide access to private attributes.
    public CourtSurface getCourtSurface() {
        return courtSurface;
    }

    public AnkleSupport getAnkleSupport() {
        return ankleSupport;
    }

    public TractionLevel getTractionLevel() {
        return tractionLevel;
    }

    // Defines the sneaker type.
    @Override
    public String getSneakerType() {
        return "Basketball";
    }

    // Creates a description using basketball-specific attributes.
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