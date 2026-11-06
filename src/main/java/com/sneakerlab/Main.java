package com.sneakerlab;

import com.sneakerlab.model.*;

public class Main {
    public static void main(String[] args) {

        // RunningSneaker usage
        RunningSneaker runningSneaker = new RunningSneaker(
                "Nike",
                "Pegasus",
                "EU 40",
                "Black",
                120.0,
                RunningSurface.ROAD,
                CushioningLevel.HIGH
        );

        System.out.println("\n===== Running Sneaker =====");
        System.out.println("Type: " + runningSneaker.getSneakerType());
        System.out.println("Brand: " + runningSneaker.getBrand());
        System.out.println("Model: " + runningSneaker.getModel());
        System.out.println("Price: $" + runningSneaker.getBasePrice());
        System.out.println("Surface: " + runningSneaker.getRunningSurface());
        System.out.println("Cushioning: " + runningSneaker.getCushioningLevel());
        System.out.println("Description: " + runningSneaker.getDescription());



        // BasketballSneaker usage
        BasketballSneaker basketballSneaker = new BasketballSneaker(
                "Nike",
                "LeBron 21",
                "EU 40",
                "Red",
                180.0,
                CourtSurface.INDOOR,
                AnkleSupport.HIGH,
                TractionLevel.HIGH
        );


        System.out.println("\n===== Basketball Sneaker =====");
        System.out.println("Type: " + basketballSneaker.getSneakerType());
        System.out.println("Brand: " + basketballSneaker.getBrand());
        System.out.println("Model: " + basketballSneaker.getModel());
        System.out.println("Price: $" + basketballSneaker.getBasePrice());
        System.out.println("Court: " + basketballSneaker.getCourtSurface());
        System.out.println("Ankle support: " + basketballSneaker.getAnkleSupport());
        System.out.println("Traction: " + basketballSneaker.getTractionLevel());
        System.out.println("Description: " + basketballSneaker.getDescription());

        // LifestyleSneaker usage
        LifestyleSneaker lifestyleSneaker = new LifestyleSneaker(
                "Adidas",
                "Samba OG",
                "EU 39",
                "White",
                110.0,
                LifestyleCategory.CLASSIC,
                UsageOccasion.EVERYDAY
        );

        System.out.println("\n===== Lifestyle Sneaker =====");
        System.out.println("Type: " + lifestyleSneaker.getSneakerType());
        System.out.println("Brand: " + lifestyleSneaker.getBrand());
        System.out.println("Model: " + lifestyleSneaker.getModel());
        System.out.println("Price: $" + lifestyleSneaker.getBasePrice());
        System.out.println("Category: " + lifestyleSneaker.getLifestyleCategory());
        System.out.println("Usage: " + lifestyleSneaker.getUsageOccasion());
        System.out.println("Description: " + lifestyleSneaker.getDescription());
    }
}