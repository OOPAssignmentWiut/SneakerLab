package com.sneakerlab.ui;

import com.sneakerlab.command.*;
import com.sneakerlab.customization.*;
import com.sneakerlab.factory.*;
import com.sneakerlab.model.*;
import com.sneakerlab.payment.*;
import com.sneakerlab.service.OrderService;

import java.util.Scanner;

public class ConsoleUI {

    private final Scanner scanner;
    private final OrderService orderService;

    public ConsoleUI() {
        scanner = new Scanner(System.in);
        orderService = new OrderService();
    }

    public void start() {

        System.out.println("==================================");
        System.out.println("\tWELCOME TO SNEAKERLAB");
        System.out.println("==================================");

        boolean running = true;

        while (running) {

            System.out.println("\nMAIN MENU");
            System.out.println("1. Start a new order");
            System.out.println("0. Exit");

            int choice = readInt("Choose an option: ", 0, 1);

            switch (choice) {

                case 1:
                    startNewOrder();
                    break;

                case 0:
                    System.out.println("\nThank you for visiting SneakerLab!");
                    running = false;
                    break;
            }
        }
    }

    private void startNewOrder() {

        System.out.println("\nAVAILABLE SNEAKERS");

        Sneaker firstSneaker = chooseSneaker();

        Order order = orderService.createOrder(firstSneaker);

        System.out.println("\nYour order has been created successfully!");

        orderMenu(order);
    }

    private void orderMenu(Order order) {

        while (orderService.hasActiveOrder()) {

            System.out.println("\n========== ORDER MENU ==========");
            System.out.println("1. Add another sneaker");
            System.out.println("2. Customise a sneaker");
            System.out.println("3. Undo last customisation");
            System.out.println("4. Review order");
            System.out.println("5. Checkout");
            System.out.println("6. Cancel order");
            System.out.println("0. Exit application");

            int choice = readInt("Choose an option: ", 0, 6);

            switch (choice) {

                case 1:
                    addSneaker();
                    break;

                case 2:
                    customiseSneaker();
                    break;

                case 3:
                    undoCustomisation();
                    break;

                case 4:
                    reviewOrder();
                    break;

                case 5:
                    checkout();
                    break;

                case 6:
                    cancelOrder();
                    break;

                case 0:
                    System.out.println("\nPlease cancel your order before exiting.");
                    break;
            }
        }
    }

    private Sneaker chooseSneaker() {

        System.out.println("\n1. Running Sneaker - Nike Pegasus ($120)");
        System.out.println("2. Basketball Sneaker - Nike LeBron 21 ($180)");
        System.out.println("3. Lifestyle Sneaker - Adidas Samba OG ($110)");

        int choice = readInt("Choose a sneaker: ", 1, 3);

        System.out.print("Enter sneaker size (e.g. EU 40): ");
        String size = readNonEmpty();

        System.out.print("Enter sneaker colour: ");
        String colour = readNonEmpty();

        switch (choice) {

            case 1:

                RunningSurface runningSurface = chooseEnum(
                        "Choose running surface:", RunningSurface.values());

                CushioningLevel cushioningLevel = chooseEnum(
                        "Choose cushioning level:", CushioningLevel.values());

                return new RunningSneakerFactory(
                        "Nike",
                        "Pegasus",
                        size,
                        colour,
                        120.0,
                        runningSurface,
                        cushioningLevel
                ).createSneaker();

            case 2:

                CourtSurface courtSurface = chooseEnum(
                        "Choose court surface:", CourtSurface.values());

                AnkleSupport ankleSupport = chooseEnum(
                        "Choose ankle support:", AnkleSupport.values());

                TractionLevel tractionLevel = chooseEnum(
                        "Choose traction level:", TractionLevel.values());

                return new BasketballSneakerFactory(
                        "Nike",
                        "LeBron 21",
                        size,
                        colour,
                        180.0,
                        courtSurface,
                        ankleSupport,
                        tractionLevel
                ).createSneaker();

            case 3:

                LifestyleCategory category = chooseEnum(
                        "Choose lifestyle category:", LifestyleCategory.values());

                UsageOccasion occasion = chooseEnum(
                        "Choose usage occasion:", UsageOccasion.values());

                return new LifestyleSneakerFactory(
                        "Adidas",
                        "Samba OG",
                        size,
                        colour,
                        110.0,
                        category,
                        occasion
                ).createSneaker();

            default:
                return null;
        }
    }

    private <T extends Enum<T>> T chooseEnum(String message, T[] options) {

        System.out.println("\n" + message);

        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }

        int choice = readInt("Choose an option: ", 1, options.length);

        return options[choice - 1];
    }

    private void addSneaker() {

        System.out.println("\nADDING ANOTHER SNEAKER");

        Sneaker sneaker = chooseSneaker();

        boolean added = orderService.addSneaker(sneaker);

        if (added) {
            System.out.println("\nSneaker added to your order successfully!");
            System.out.println("Current order total: $" +
                    orderService.getCurrentOrder().getTotal());
        } else {
            System.out.println("\nUnable to add sneaker to your order.");
        }
    }

    private void customiseSneaker() {

        Order order = orderService.getCurrentOrder();

        displaySneakers(order);

        int sneakerIndex = readInt(
                "Choose a sneaker to customise: ",
                1,
                order.getSneakerCount()
        ) - 1;

        System.out.println("\nCUSTOMISATION OPTIONS");
        System.out.println("1. Premium laces (+$10)");
        System.out.println("2. Cushioned insoles (+$15)");
        System.out.println("3. Waterproof coating (+$20)");

        int choice = readInt("Choose a customisation: ", 1, 3);

        boolean successful = false;

        switch (choice) {

            case 1:
                successful = orderService.applyCustomization(
                        sneakerIndex, PremiumLaces::new);
                break;

            case 2:
                successful = orderService.applyCustomization(
                        sneakerIndex, CushionedInsole::new);
                break;

            case 3:
                successful = orderService.applyCustomization(
                        sneakerIndex, WaterproofCoating::new);
                break;
        }

        if (successful) {

            SneakerComponent sneaker = order.getSneaker(sneakerIndex);

            System.out.println("\nCustomisation added successfully!");
            System.out.println("Updated description: " + sneaker.getDescription());
            System.out.println("Updated sneaker price: $" + sneaker.getPrice());
            System.out.println("Updated order total: $" + order.getTotal());

        } else {
            System.out.println("\nUnable to apply customisation.");
        }
    }

    private void undoCustomisation() {

        Order order = orderService.getCurrentOrder();

        displaySneakers(order);

        int sneakerIndex = readInt(
                "Choose a sneaker to undo its last customisation: ",
                1,
                order.getSneakerCount()
        ) - 1;

        boolean successful = orderService.undoLastCustomization(sneakerIndex);

        if (successful) {

            SneakerComponent sneaker = order.getSneaker(sneakerIndex);

            System.out.println("\nLast customisation undone successfully!");
            System.out.println("Updated description: " + sneaker.getDescription());
            System.out.println("Updated sneaker price: $" + sneaker.getPrice());
            System.out.println("Updated order total: $" + order.getTotal());

        } else {
            System.out.println("\nThere are no customisations to undo for this sneaker.");
        }
    }

    private void reviewOrder() {

        Order order = orderService.getCurrentOrder();

        System.out.println("\n========== ORDER REVIEW ==========");

        displaySneakers(order);

        System.out.println("\nNumber of sneakers: " + order.getSneakerCount());
        System.out.println("Total price: $" + order.getTotal());
        System.out.println("Order status: " + order.getStatus());
    }

    private void checkout() {

        reviewOrder();

        System.out.println("\nCHECKOUT");
        System.out.println("1. Pay by card");
        System.out.println("2. Pay by cash");
        System.out.println("0. Return to order menu");

        int choice = readInt("Choose payment method: ", 0, 2);

        if (choice == 0) {
            return;
        }

        IPaymentMethod paymentMethod;

        if (choice == 1) {
            paymentMethod = new CardPayment();
        } else {
            paymentMethod = new CashPayment();
        }

        boolean successful = orderService.processPayment(paymentMethod);

        if (successful) {

            System.out.println("\nPayment successful!");
            System.out.println("Your order has been confirmed.");
            System.out.println("Thank you for shopping with SneakerLab!");

        } else {

            System.out.println("\nPayment was unsuccessful.");
            System.out.println("Your order has not been confirmed.");
            System.out.println("You can try another payment method or cancel your order.");
        }
    }

    private void cancelOrder() {

        System.out.println("\nAre you sure you want to cancel your order?");
        System.out.println("1. Yes, cancel my order");
        System.out.println("2. No, return to order menu");

        int choice = readInt("Choose an option: ", 1, 2);

        if (choice == 1) {

            boolean successful = orderService.cancelOrder();

            if (successful) {
                System.out.println("\nYour order has been cancelled.");
            } else {
                System.out.println("\nUnable to cancel your order.");
            }

        } else {
            System.out.println("\nReturning to order menu.");
        }
    }

    private void displaySneakers(Order order) {

        System.out.println("\nYOUR SNEAKERS");

        for (int i = 0; i < order.getSneakerCount(); i++) {

            SneakerComponent sneaker = order.getSneaker(i);

            System.out.println("\nSneaker " + (i + 1));
            System.out.println("Description: " + sneaker.getDescription());
            System.out.println("Price: $" + sneaker.getPrice());
        }

        System.out.println("\nOrder total: $" + order.getTotal());
    }

    private int readInt(String message, int minimum, int maximum) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine();

            try {

                int choice = Integer.parseInt(input.trim());

                if (choice >= minimum && choice <= maximum) {
                    return choice;
                }

                System.out.println("Please enter a number between "
                        + minimum + " and " + maximum + ".");

            } catch (NumberFormatException e) {

                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private String readNonEmpty() {

        while (true) {

            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.print("This field cannot be empty. Please try again: ");
        }
    }
}
