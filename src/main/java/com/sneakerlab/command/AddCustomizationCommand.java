package com.sneakerlab.command;

import com.sneakerlab.customization.CustomizationSession;
import com.sneakerlab.model.SneakerComponent;

import java.util.function.Function;

public class AddCustomizationCommand implements SneakerCommand {

    private CustomizationSession session;
    private Function<SneakerComponent, SneakerComponent> customization;

    private SneakerComponent previousSneaker;
    private boolean executed;

    public AddCustomizationCommand(
            CustomizationSession session,
            Function<SneakerComponent, SneakerComponent> customization) {

        if (session == null) {
            throw new IllegalArgumentException("Customization session cannot be null.");
        }

        if (customization == null) {
            throw new IllegalArgumentException("Customization cannot be null.");
        }

        this.session = session;
        this.customization = customization;
        this.executed = false;
    }

    @Override
    public boolean execute() {

        if (executed) {
            return false;
        }

        previousSneaker = session.getCurrentSneaker();

        SneakerComponent customizedSneaker = customization.apply(previousSneaker);
        session.applyCustomization(customizedSneaker);

        executed = true;
        return true;
    }

    @Override
    public void undo() {

        if (!executed) {
            return;
        }

        session.restore(previousSneaker);

        executed = false;
    }
}
