
package com.sneakerlab.factory;

import com.sneakerlab.model.CushioningLevel;
import com.sneakerlab.model.RunningSneaker;
import com.sneakerlab.model.RunningSurface;
import com.sneakerlab.model.Sneaker;

public class RunningSneakerFactory extends SneakerFactory {

    private final String brand;
    private final String model;
    private final String size;
    private final String colour;
    private final double basePrice;

    private final RunningSurface runningSurface;
    private final CushioningLevel cushioningLevel;

    public RunningSneakerFactory(
            String brand,
            String model,
            String size,
            String colour,
            double basePrice,
            RunningSurface runningSurface,
            CushioningLevel cushioningLevel) {

        this.brand = brand;
        this.model = model;
        this.size = size;
        this.colour = colour;
        this.basePrice = basePrice;
        this.runningSurface = runningSurface;
        this.cushioningLevel = cushioningLevel;
    }

    @Override
    public Sneaker createSneaker() {

        return new RunningSneaker(
                brand,
                model,
                size,
                colour,
                basePrice,
                runningSurface,
                cushioningLevel
        );
    }
}
