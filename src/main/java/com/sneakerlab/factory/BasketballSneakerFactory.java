package com.sneakerlab.factory;

import com.sneakerlab.model.BasketballSneaker;
import com.sneakerlab.model.CourtSurface;
import com.sneakerlab.model.AnkleSupport;
import com.sneakerlab.model.TractionLevel;
import com.sneakerlab.model.Sneaker;

public class BasketballSneakerFactory extends SneakerFactory {

    private final String brand;
    private final String model;
    private final String size;
    private final String colour;
    private final double basePrice;

    private final CourtSurface courtSurface;
    private final AnkleSupport ankleSupport;
    private final TractionLevel tractionLevel;

    public BasketballSneakerFactory(
            String brand,
            String model,
            String size,
            String colour,
            double basePrice,
            CourtSurface courtSurface,
            AnkleSupport ankleSupport,
            TractionLevel tractionLevel
    ) {
        this.brand = brand;
        this.model = model;
        this.size = size;
        this.colour = colour;
        this.basePrice = basePrice;
        this.courtSurface = courtSurface;
        this.ankleSupport = ankleSupport;
        this.tractionLevel = tractionLevel;
    }

    // Creates and returns a basketball sneaker.
    @Override
    public Sneaker createSneaker() {
        return new BasketballSneaker(
                brand,
                model,
                size,
                colour,
                basePrice,
                courtSurface,
                ankleSupport,
                tractionLevel
        );
    }
}


