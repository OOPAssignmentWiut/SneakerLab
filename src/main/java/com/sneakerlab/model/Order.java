
package com.sneakerlab.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {

    private final List<SneakerComponent> sneakers;
    private OrderStatus status;

    public Order(SneakerComponent firstSneaker) {

        if (firstSneaker == null) {
            throw new IllegalArgumentException("Sneaker cannot be null.");
        }

        sneakers = new ArrayList<>();
        sneakers.add(firstSneaker);

        status = OrderStatus.PENDING;
    }

    public boolean addSneaker(SneakerComponent sneaker) {

        if (sneaker == null) {
            throw new IllegalArgumentException("Sneaker cannot be null.");
        }

        if (status != OrderStatus.PENDING) {
            return false;
        }

        sneakers.add(sneaker);
        return true;
    }

    public List<SneakerComponent> getSneakers() {
        return Collections.unmodifiableList(sneakers);
    }

    public SneakerComponent getSneaker(int index) {
        return sneakers.get(index);
    }

    // Update a sneaker after customization or undo.
    public boolean updateSneaker(int index, SneakerComponent updatedSneaker) {

        if (updatedSneaker == null) {
            throw new IllegalArgumentException("Updated sneaker cannot be null.");
        }

        if (status != OrderStatus.PENDING) {
            return false;
        }

        if (index < 0 || index >= sneakers.size()) {
            return false;
        }

        sneakers.set(index, updatedSneaker);
        return true;
    }

    public double getTotal() {

        double total = 0;

        for (SneakerComponent sneaker : sneakers) {
            total += sneaker.getPrice();
        }

        return total;
    }

    public int getSneakerCount() {
        return sneakers.size();
    }

    public OrderStatus getStatus() {
        return status;
    }

    public boolean confirm(boolean paymentSuccessful) {

        if (status != OrderStatus.PENDING || !paymentSuccessful) {
            return false;
        }

        status = OrderStatus.CONFIRMED;
        return true;
    }

    public boolean cancel() {

        if (status != OrderStatus.PENDING) {
            return false;
        }

        status = OrderStatus.CANCELLED;
        return true;
    }
}
