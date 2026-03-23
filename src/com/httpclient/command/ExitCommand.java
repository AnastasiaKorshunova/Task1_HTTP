package com.httpclient.command;

/**
 * Command to exit the application.
 */
public class ExitCommand implements Command {
    private boolean shouldExit = false;

    @Override
    public void execute() {
        System.out.println("Exiting application. Goodbye!");
        shouldExit = true;
    }

    public boolean shouldExit() {
        return shouldExit;
    }
}
