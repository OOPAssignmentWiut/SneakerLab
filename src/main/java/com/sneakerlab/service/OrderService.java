package com.sneakerlab.service;

import com.sneakerlab.command.AddCustomizationCommand;
import com.sneakerlab.command.UndoManager;
import com.sneakerlab.customization.CustomizationSession;
import com.sneakerlab.model.Order;
import com.sneakerlab.model.OrderStatus;
import com.sneakerlab.model.SneakerComponent;
import com.sneakerlab.payment.IPaymentMethod;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class OrderService {

    private Order currentOrder;

    private final List<CustomizationSession> customizationSessions;
    private final List<UndoManager> undoManagers;

    public OrderService() {
        customizationSessions = new ArrayList<>();
        undoManagers = new ArrayList<>();
    }

    public Order createOrder(SneakerComponent firstSneaker) {

        if (firstSneaker == null) {
            throw new IllegalArgumentException("Sneaker cannot be null.");
        }

        if (hasActiveOrder()) {
            throw new IllegalStateException("An active order already exists.");
        }

        currentOrder = new Order(firstSneaker);

        customizationSessions.clear();
        undoManagers.clear();

        createCustomizationTools(firstSneaker);

        return currentOrder;
    }

    public boolean addSneaker(SneakerComponent sneaker) {

        if (!hasActiveOrder()) {
            return false;
        }

        if (sneaker == null) {
            throw new IllegalArgumentException("Sneaker cannot be null.");
        }

        boolean added = currentOrder.addSneaker(sneaker);

        if (added) {
            createCustomizationTools(sneaker);
        }

        return added;
    }

    private void createCustomizationTools(SneakerComponent sneaker) {

        customizationSessions.add(new CustomizationSession(sneaker));
        undoManagers.add(new UndoManager());
    }

    public boolean applyCustomization(
            int sneakerIndex,
            Function<SneakerComponent, SneakerComponent> customization) {

        if (!hasActiveOrder()) {
            return false;
        }

        if (customization == null) {
            throw new IllegalArgumentException("Customization cannot be null.");
        }

        if (!isValidSneakerIndex(sneakerIndex)) {
            return false;
        }

        CustomizationSession session = customizationSessions.get(sneakerIndex);
        UndoManager undoManager = undoManagers.get(sneakerIndex);

        boolean successful = undoManager.executeCommand(
                new AddCustomizationCommand(session, customization)
        );

        if (successful) {
            currentOrder.updateSneaker(
                    sneakerIndex,
                    session.getCurrentSneaker()
            );
        }

        return successful;
    }

    public boolean undoLastCustomization(int sneakerIndex) {

        if (!hasActiveOrder()) {
            return false;
        }

        if (!isValidSneakerIndex(sneakerIndex)) {
            return false;
        }

        CustomizationSession session = customizationSessions.get(sneakerIndex);
        UndoManager undoManager = undoManagers.get(sneakerIndex);

        boolean undone = undoManager.undoLastCommand();

        if (undone) {
            currentOrder.updateSneaker(
                    sneakerIndex,
                    session.getCurrentSneaker()
            );
        }

        return undone;
    }

    public boolean processPayment(IPaymentMethod paymentMethod) {

        if (!hasActiveOrder() || paymentMethod == null) {
            return false;
        }

        double total = currentOrder.getTotal();

        boolean paymentSuccessful = paymentMethod.pay(total);

        return currentOrder.confirm(paymentSuccessful);
    }

    public boolean cancelOrder() {

        if (!hasActiveOrder()) {
            return false;
        }

        return currentOrder.cancel();
    }

    public Order getCurrentOrder() {
        return currentOrder;
    }

    public boolean hasActiveOrder() {
        return currentOrder != null && currentOrder.getStatus() == OrderStatus.PENDING;
    }

    private boolean isValidSneakerIndex(int index) {
        return index >= 0 && index < customizationSessions.size();
    }
}
