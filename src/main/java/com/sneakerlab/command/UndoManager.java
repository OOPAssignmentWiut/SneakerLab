package com.sneakerlab.command;

import java.util.ArrayDeque;
import java.util.Deque;

public class UndoManager {

    private final Deque<SneakerCommand> commandHistory;

    public UndoManager() {
        commandHistory = new ArrayDeque<>();
    }

    public boolean executeCommand(SneakerCommand command) {

        if (command == null) {
            throw new IllegalArgumentException("Command cannot be null.");
        }

        boolean successful = command.execute();

        if (successful) {
            commandHistory.push(command);
        }

        return successful;
    }

    public boolean undoLastCommand() {

        if (commandHistory.isEmpty()) {
            return false;
        }

        SneakerCommand lastCommand = commandHistory.pop();

        lastCommand.undo();

        return true;
    }
}
