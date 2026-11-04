package com.sneakerlab;

import com.sneakerlab.model.*;

public class Main {
    public static void main(String[] args) {

        RunningSneaker runningSneaker = new RunningSneaker(
                "Nike",
                "Pegasus",
                "EU 40",
                "Black",
                120.0,
                RunningSurface.ROAD,
                CushioningLevel.HIGH
        );

        System.out.println("Type: " + runningSneaker.getSneakerType());
        System.out.println("Brand: " + runningSneaker.getBrand());
        System.out.println("Model: " + runningSneaker.getModel());
        System.out.println("Price: $" + runningSneaker.getBasePrice());
        System.out.println("Surface: " + runningSneaker.getRunningSurface());
        System.out.println("Cushioning: " + runningSneaker.getCushioningLevel());
        System.out.println("Description: " + runningSneaker.getDescription());
    }
}
