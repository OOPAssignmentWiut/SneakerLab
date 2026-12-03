
package com.sneakerlab;

import com.sneakerlab.factory.*;
import com.sneakerlab.model.*;
import com.sneakerlab.customization.*;
import com.sneakerlab.command.*;

public class Main {

    public static void main(String[] args) {

        // Demonstrating how to create different sneaker types through FACTORY METHOD.
        Sneaker runningSneaker = createSneaker(1);
        displaySneaker(runningSneaker);

        Sneaker basketballSneaker = createSneaker(2);
        displaySneaker(basketballSneaker);

        Sneaker lifestyleSneaker = createSneaker(3);
        displaySneaker(lifestyleSneaker);


        // Demonstrating the DECORATOR DESIGN PATTERN.
        System.out.println("\nDECORATOR PATTERN DEMONSTRATION");

        SneakerComponent customizedSneaker = runningSneaker;

        System.out.println("\nOriginal price: $" + customizedSneaker.getPrice());

        customizedSneaker = new PremiumLaces(customizedSneaker);
        System.out.println("After adding premium laces: $" + customizedSneaker.getPrice());

        customizedSneaker = new CushionedInsole(customizedSneaker);
        System.out.println("After adding cushioned insole: $" + customizedSneaker.getPrice());

        customizedSneaker = new WaterproofCoating(customizedSneaker);
        System.out.println("After adding waterproof coating: $" + customizedSneaker.getPrice());

        System.out.println("\nFinal description: " + customizedSneaker.getDescription());
        System.out.println("Original sneaker price after customisation: $" + runningSneaker.getPrice());


        // Demonstrating the COMMAND DESIGN PATTERN.
        System.out.println("\nCOMMAND PATTERN DEMONSTRATION");

        Sneaker commandSneaker = createSneaker(1);

        CustomizationSession session = new CustomizationSession(commandSneaker);
        UndoManager undoManager = new UndoManager();

        System.out.println("\nAdding premium laces:");
        undoManager.executeCommand(
                new AddCustomizationCommand(session, PremiumLaces::new));

        System.out.println("Price: $" + session.getCurrentSneaker().getPrice());
        System.out.println("Description: " + session.getCurrentSneaker().getDescription());

        System.out.println("\nAdding cushioned insoles:");
        undoManager.executeCommand(
                new AddCustomizationCommand(session, CushionedInsole::new));

        System.out.println("Price: $" + session.getCurrentSneaker().getPrice());
        System.out.println("Description: " + session.getCurrentSneaker().getDescription());

        System.out.println("\nAdding waterproof coating:");
        undoManager.executeCommand(
                new AddCustomizationCommand(session, WaterproofCoating::new));

        System.out.println("Price: $" + session.getCurrentSneaker().getPrice());
        System.out.println("Description: " + session.getCurrentSneaker().getDescription());

        System.out.println("\nUndoing last customization:");
        undoManager.undoLastCommand();

        System.out.println("Price: $" + session.getCurrentSneaker().getPrice());
        System.out.println("Description: " + session.getCurrentSneaker().getDescription());

        System.out.println("\nUndoing last customization:");
        undoManager.undoLastCommand();

        System.out.println("Price: $" + session.getCurrentSneaker().getPrice());
        System.out.println("Description: " + session.getCurrentSneaker().getDescription());

        System.out.println("\nUndoing last customization:");
        undoManager.undoLastCommand();

        System.out.println("Price: $" + session.getCurrentSneaker().getPrice());
        System.out.println("Description: " + session.getCurrentSneaker().getDescription());

        System.out.println("\nTrying to undo with empty command history:");
        boolean undone = undoManager.undoLastCommand();

        if (!undone) {
            System.out.println("Nothing to undo. Command history is empty.");
        }

    }

    /*
     * FACTORY METHOD DESIGN PATTERN
     *
     * Purpose:
     * The Factory Method pattern separates object creation from the code
     * that uses those objects.
     *
     * Instead of directly constructing RunningSneaker, BasketballSneaker
     * or LifestyleSneaker here, we select the appropriate factory.
     * Each concrete factory is responsible for creating its corresponding
     * sneaker object.
     *
     * Why is this useful?
     * It keeps sneaker construction out of the ordering workflow.
     * If we introduce new sneaker types or change their construction
     * requirements, we can add or modify concrete factories without
     * putting all their construction details into the ordering code.
     *
     * Future use:
     * The console UI will collect the customer's sneaker selection and
     * details. The ordering service can then select the appropriate
     * factory and receive the created object as a Sneaker.
     *
     * This method currently demonstrates that workflow using sample data.
     */
    private static Sneaker createSneaker(int choice) {

        SneakerFactory factory;

        switch (choice) {

            case 1:
                factory = new RunningSneakerFactory(
                        "Nike",
                        "Pegasus",
                        "EU 40",
                        "Black",
                        120.0,
                        RunningSurface.ROAD,
                        CushioningLevel.HIGH
                );
                break;

            case 2:
                factory = new BasketballSneakerFactory(
                        "Nike",
                        "LeBron 21",
                        "EU 40",
                        "Red",
                        180.0,
                        CourtSurface.INDOOR,
                        AnkleSupport.HIGH,
                        TractionLevel.HIGH
                );
                break;

            case 3:
                factory = new LifestyleSneakerFactory(
                        "Adidas",
                        "Samba OG",
                        "EU 39",
                        "White",
                        110.0,
                        LifestyleCategory.CLASSIC,
                        UsageOccasion.EVERYDAY
                );
                break;

            default:
                throw new IllegalArgumentException(
                        "Invalid sneaker selection. Please choose 1, 2 or 3."
                );
        }

        // The selected factory creates the sneaker.
        // We receive it through the common abstract Sneaker type.
        return factory.createSneaker();
    }

    // Displays properties shared by all sneaker types.
    private static void displaySneaker(Sneaker sneaker) {

        System.out.println("\n===== " + sneaker.getSneakerType() + " Sneaker =====");
        System.out.println("Type: " + sneaker.getSneakerType());
        System.out.println("Brand: " + sneaker.getBrand());
        System.out.println("Model: " + sneaker.getModel());
        System.out.println("Size: " + sneaker.getSize());
        System.out.println("Colour: " + sneaker.getColour());
        System.out.println("Price: $" + sneaker.getBasePrice());
        System.out.println("Description: " + sneaker.getDescription());
    }
}