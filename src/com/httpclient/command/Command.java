package com.httpclient.command;

/**
 * Command interface following the Command Pattern.
 * Each command encapsulates a specific HTTP operation.
 */
public interface Command {
    /**
     * Executes the command.
     */
    void execute();
}
