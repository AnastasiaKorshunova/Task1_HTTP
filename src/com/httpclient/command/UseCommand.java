package com.httpclient.command;

import com.httpclient.config.ResourceManager;

/**
 * Command to switch between different API resources.
 */
public class UseCommand implements Command {
    private final ResourceManager resourceManager;
    private final String resourceName;

    public UseCommand(ResourceManager resourceManager, String resourceName) {
        this.resourceManager = resourceManager;
        this.resourceName = resourceName;
    }

    @Override
    public void execute() {
        if (resourceName == null || resourceName.trim().isEmpty()) {
            System.err.println("Error: Resource name is required. Usage: use <resource>");
            System.out.println("Available resources: " + String.join(", ", resourceManager.getAvailableResources()));
            return;
        }

        boolean success = resourceManager.setCurrentResource(resourceName.trim());
        if (success) {
            System.out.println("Switched to resource: " + resourceManager.getCurrentResourceName());
            System.out.println("URL: " + resourceManager.getCurrentResourceUrl());
        } else {
            System.err.println("Unknown resource: " + resourceName);
            System.out.println("Available resources: " + String.join(", ", resourceManager.getAvailableResources()));
        }
    }
}
