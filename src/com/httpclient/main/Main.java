package com.httpclient.main;

import com.httpclient.command.Command;
import com.httpclient.config.ResourceManager;
import com.httpclient.factory.CommandFactory;
import com.httpclient.handler.ResponseHandler;
import com.httpclient.service.HttpClientService;
import com.httpclient.service.JsonService;

import java.util.Scanner;

/**
 * Main class that runs the HTTP Client application.
 * Implements an infinite console loop to process user commands.
 */
public class Main {
    public static void main(String[] args) {
        // Initialize services and components
        HttpClientService httpClientService = new HttpClientService();
        JsonService jsonService = new JsonService();
        ResponseHandler responseHandler = new ResponseHandler(jsonService);
        ResourceManager resourceManager = new ResourceManager();
        Scanner scanner = new Scanner(System.in);

        CommandFactory commandFactory = new CommandFactory(
                httpClientService,
                responseHandler,
                resourceManager,
                scanner
        );

        // Display welcome message
        displayWelcome();

        // Main command loop
        while (true) {
            try {
                System.out.print("> ");
                String input = scanner.nextLine();

                // Skip empty input
                if (input == null || input.trim().isEmpty()) {
                    continue;
                }

                // Create and execute command
                Command command = commandFactory.createCommand(input);
                if (command != null) {
                    command.execute();

                    // Check if exit command was executed
                    if (commandFactory.getExitCommand().shouldExit()) {
                        break;
                    }
                }
            } catch (Exception e) {
                System.err.println("An error occurred: " + e.getMessage());
                System.out.println("Type 'help' for assistance.");
            }
        }

        // Clean up
        scanner.close();
    }

    /**
     * Displays the welcome message when the application starts.
     */
    private static void displayWelcome() {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║         HTTP Client - Console Application             ║");
        System.out.println("║                                                        ║");
        System.out.println("║  Interact with JSONPlaceholder API                     ║");
        System.out.println("║  Type 'help' for available commands                    ║");
        System.out.println("║  Type 'exit' to quit                                   ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();
    }
}
