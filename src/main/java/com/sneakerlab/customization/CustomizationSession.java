package com.sneakerlab.customization;

import com.sneakerlab.model.SneakerComponent;

import java.util.Objects;

public class CustomizationSession {

    private SneakerComponent currentSneaker;

    public CustomizationSession(SneakerComponent startingSneaker) {
        this.currentSneaker = Objects.requireNonNull(
                startingSneaker, "A customisation session must start with a sneaker");
    }

    public SneakerComponent getCurrentSneaker() {
        return currentSneaker;
    }

    public void applyCustomization(SneakerComponent customizedSneaker) {
        this.currentSneaker = Objects.requireNonNull(
                customizedSneaker, "Customised sneaker cannot be null");
    }

    public void restore(SneakerComponent previousSneaker) {
        this.currentSneaker = Objects.requireNonNull(
                previousSneaker, "Cannot restore a null sneaker");
    }
}