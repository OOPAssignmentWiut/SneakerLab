package com.sneakerlab.command;

public interface SneakerCommand {

    boolean execute();

    void undo();
}