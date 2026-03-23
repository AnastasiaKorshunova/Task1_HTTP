package com.httpclient.command;

import com.httpclient.config.ResourceManager;

/**
 * Command to display help information.
 */
public class HelpCommand implements Command {
    private final ResourceManager resourceManager;

    public HelpCommand(ResourceManager resourceManager) {
        this.resourceManager = resourceManager;
    }

    @Override
    public void execute() {
        System.out.println("\n========== HTTP Client Help ==========");
        System.out.println("Available commands:");
        System.out.println("  get-all              - Get all resources");
        System.out.println("  get <id>             - Get a single resource by ID");
        System.out.println("  post                 - Create a new resource");
        System.out.println("  put <id>             - Update an existing resource");
        System.out.println("  delete <id>          - Delete a resource");
        System.out.println("  use <resource>       - Switch to a different resource (todos, posts, users)");
        System.out.println("  help                 - Display this help message");
        System.out.println("  exit                 - Exit the application");
        System.out.println("\nCurrently using: " + resourceManager.getCurrentResourceName());
        System.out.println("Current URL: " + resourceManager.getCurrentResourceUrl());
        System.out.println("======================================\n");
    }
}
