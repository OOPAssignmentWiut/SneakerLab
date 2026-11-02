package com.sneakerlab.model;

public class RunningSneaker extends Sneaker {

    private RunningSurface runningSurface;
    private CushioningLevel cushioningLevel;

    public RunningSneaker(
            String brand,
            String model,
            String size,
            String colour,
            double basePrice,
            RunningSurface runningSurface,
            CushioningLevel cushioningLevel) {
        super(
                brand,
                model,
                size,
                colour,
                basePrice);

        if (runningSurface == null) {
            throw new IllegalArgumentException("Running surface cannot be null.");
        }

        if (cushioningLevel == null) {
            throw new IllegalArgumentException("Cushioning level cannot be null.");
        }

        this.runningSurface = runningSurface;
        this.cushioningLevel = cushioningLevel;
    }

    public RunningSurface getRunningSurface() {
        return runningSurface;
    }

    public CushioningLevel getCushioningLevel() {
        return cushioningLevel;
    }

    @Override
    public String getSneakerType() {
        return "Running";
    }

    @Override
    public String getDescription() {
        return "Running sneaker designed for " +
                runningSurface.name().toLowerCase() +
                " surfaces, with " +
                cushioningLevel.name().toLowerCase() +
                " cushioning.";
    }
}
