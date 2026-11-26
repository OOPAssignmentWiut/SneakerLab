
package com.sneakerlab.factory;

import com.sneakerlab.model.LifestyleCategory;
import com.sneakerlab.model.LifestyleSneaker;
import com.sneakerlab.model.Sneaker;
import com.sneakerlab.model.UsageOccasion;

public class LifestyleSneakerFactory extends SneakerFactory {

    private final String brand;
    private final String model;
    private final String size;
    private final String colour;
    private final double basePrice;

    private final LifestyleCategory lifestyleCategory;
    private final UsageOccasion usageOccasion;

    public LifestyleSneakerFactory(
            String brand,
            String model,
            String size,
            String colour,
            double basePrice,
            LifestyleCategory lifestyleCategory,
            UsageOccasion usageOccasion) {

        this.brand = brand;
        this.model = model;
        this.size = size;
        this.colour = colour;
        this.basePrice = basePrice;
        this.lifestyleCategory = lifestyleCategory;
        this.usageOccasion = usageOccasion;
    }

    @Override
    public Sneaker createSneaker() {

        return new LifestyleSneaker(
                brand,
                model,
                size,
                colour,
                basePrice,
                lifestyleCategory,
                usageOccasion
        );
    }
}
