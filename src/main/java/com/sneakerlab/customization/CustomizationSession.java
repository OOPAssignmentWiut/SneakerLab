package com.sneakerlab.customization;

import com.sneakerlab.model.SneakerComponent;

public class CustomizationSession {

    private SneakerComponent currentSneaker;

    public CustomizationSession(SneakerComponent startingSneaker) {
        if (startingSneaker == null) {
            throw new IllegalArgumentException(
                    "A customisation session must start with a sneaker.");
        }

        this.currentSneaker = startingSneaker;
    }

    public SneakerComponent getCurrentSneaker() {
        return currentSneaker;
    }

    public void applyCustomization(SneakerComponent customizedSneaker) {
        if (customizedSneaker == null) {
            throw new IllegalArgumentException(
                    "Customised sneaker cannot be null.");
        }

        this.currentSneaker = customizedSneaker;
    }

    public void restore(SneakerComponent previousSneaker) {
        if (previousSneaker == null) {
            throw new IllegalArgumentException(
                    "Cannot restore a null sneaker.");
        }

        this.currentSneaker = previousSneaker;
    }
}