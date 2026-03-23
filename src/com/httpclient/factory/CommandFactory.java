package com.httpclient.factory;

import com.httpclient.command.*;
import com.httpclient.config.ResourceManager;
import com.httpclient.handler.ResponseHandler;
import com.httpclient.service.HttpClientService;

import java.util.Scanner;

/**
 * Factory class for creating Command instances based on user input.
 * Follows the Factory Pattern to decouple command creation from execution.
 */
public class CommandFactory {
    private final HttpClientService httpClientService;
    private final ResponseHandler responseHandler;
    private final ResourceManager resourceManager;
    private final Scanner scanner;
    private final ExitCommand exitCommand;

    public CommandFactory(HttpClientService httpClientService,
                          ResponseHandler responseHandler,
                          ResourceManager resourceManager,
                          Scanner scanner) {
        this.httpClientService = httpClientService;
        this.responseHandler = responseHandler;
        this.resourceManager = resourceManager;
        this.scanner = scanner;
        this.exitCommand = new ExitCommand();
    }

    /**
     * Creates a Command instance based on the input string.
     *
     * @param input the user input string
     * @return Command instance or null if command is invalid
     */
    public Command createCommand(String input) {
        if (input == null || input.trim().isEmpty()) {
            return null;
        }

        String[] parts = input.trim().split("\\s+", 2);
        String commandName = parts[0].toLowerCase();
        String argument = parts.length > 1 ? parts[1] : null;

        switch (commandName) {
            case "get-all":
                return new GetAllCommand(httpClientService, responseHandler, resourceManager);

            case "get":
                return new GetCommand(httpClientService, responseHandler, resourceManager, argument);

            case "post":
                return new PostCommand(httpClientService, responseHandler, resourceManager, scanner);

            case "put":
                return new PutCommand(httpClientService, responseHandler, resourceManager, scanner, argument);

            case "delete":
                return new DeleteCommand(httpClientService, responseHandler, resourceManager, argument);

            case "use":
                return new UseCommand(resourceManager, argument);

            case "help":
                return new HelpCommand(resourceManager);

            case "exit":
                return exitCommand;

            default:
                System.err.println("Unknown command: " + commandName);
                System.out.println("Type 'help' for a list of available commands.");
                return null;
        }
    }

    /**
     * Returns the exit command instance to check if application should exit.
     *
     * @return the ExitCommand instance
     */
    public ExitCommand getExitCommand() {
        return exitCommand;
    }
}
