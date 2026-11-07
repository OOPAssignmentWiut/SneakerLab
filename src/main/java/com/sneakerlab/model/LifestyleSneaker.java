package com.sneakerlab.model;

public class LifestyleSneaker extends Sneaker{
    private LifestyleCategory lifestyleCategory;
    private UsageOccasion usageOccasion;

    public LifestyleSneaker(
            String brand,
            String model,
            String size,
            String colour,
            double basePrice,
            LifestyleCategory lifestyleCategory,
            UsageOccasion usageOccasion) {
        super(brand, model, size, colour, basePrice);

        if (lifestyleCategory == null) {
            throw new IllegalArgumentException(
                    "Lifestyle category can not be null.");
        }

        if (usageOccasion == null) {
            throw new IllegalArgumentException(
                    "Usage occasion can not be null.");
        }

        this.lifestyleCategory = lifestyleCategory;
        this.usageOccasion = usageOccasion;
    }

    public LifestyleCategory getLifestyleCategory() {
        return lifestyleCategory;
    }

    public UsageOccasion getUsageOccasion() {
        return usageOccasion;
    }


    @Override
    public String getSneakerType() {
        return "Lifestyle";
    }

    @Override
    public String getDescription() {
        return "Lifestyle sneaker designed in the " +
                lifestyleCategory.name().toLowerCase() +
                " style for " +
                usageOccasion.name().toLowerCase() +
                " use.";
    }
}
