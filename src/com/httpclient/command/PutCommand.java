package com.httpclient.command;

import com.httpclient.config.ResourceManager;
import com.httpclient.handler.ResponseHandler;
import com.httpclient.service.HttpClientService;

import java.net.http.HttpResponse;
import java.util.Scanner;

/**
 * Command to update an existing resource via PUT request.
 */
public class PutCommand implements Command {
    private final HttpClientService httpClientService;
    private final ResponseHandler responseHandler;
    private final ResourceManager resourceManager;
    private final Scanner scanner;
    private final String id;

    public PutCommand(HttpClientService httpClientService,
                      ResponseHandler responseHandler,
                      ResourceManager resourceManager,
                      Scanner scanner,
                      String id) {
        this.httpClientService = httpClientService;
        this.responseHandler = responseHandler;
        this.resourceManager = resourceManager;
        this.scanner = scanner;
        this.id = id;
    }

    @Override
    public void execute() {
        try {
            if (id == null || id.trim().isEmpty()) {
                System.err.println("Error: ID is required for PUT command. Usage: put <id>");
                return;
            }

            String url = resourceManager.getCurrentResourceUrl() + "/" + id;
            System.out.println("Updating " + resourceManager.getCurrentResourceName() + " with ID: " + id + "...");

            String jsonBody = promptForData();
            if (jsonBody == null) {
                System.out.println("Operation cancelled.");
                return;
            }

            HttpResponse<String> response = httpClientService.sendPutRequest(url, jsonBody);
            responseHandler.displayResponse(response);
        } catch (Exception e) {
            System.err.println("Error executing PUT request: " + e.getMessage());
        }
    }

    private String promptForData() {
        String resourceType = resourceManager.getCurrentResourceName();

        if (resourceType.equalsIgnoreCase("todos")) {
            return promptForTodo();
        } else if (resourceType.equalsIgnoreCase("posts")) {
            return promptForPost();
        } else if (resourceType.equalsIgnoreCase("users")) {
            return promptForUser();
        } else {
            System.out.println("Enter JSON body (single line):");
            return scanner.nextLine();
        }
    }

    private String promptForTodo() {
        System.out.print("Enter userId: ");
        String userId = scanner.nextLine();
        System.out.print("Enter title: ");
        String title = scanner.nextLine();
        System.out.print("Enter completed (true/false): ");
        String completed = scanner.nextLine();

        return String.format("{\"id\": %s, \"userId\": %s, \"title\": \"%s\", \"completed\": %s}",
                id, userId, title.replace("\"", "\\\""), completed);
    }

    private String promptForPost() {
        System.out.print("Enter userId: ");
        String userId = scanner.nextLine();
        System.out.print("Enter title: ");
        String title = scanner.nextLine();
        System.out.print("Enter body: ");
        String body = scanner.nextLine();

        return String.format("{\"id\": %s, \"userId\": %s, \"title\": \"%s\", \"body\": \"%s\"}",
                id, userId, title.replace("\"", "\\\""), body.replace("\"", "\\\""));
    }

    private String promptForUser() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        return String.format("{\"id\": %s, \"name\": \"%s\", \"username\": \"%s\", \"email\": \"%s\"}",
                id, name.replace("\"", "\\\""), username.replace("\"", "\\\""), email.replace("\"", "\\\""));
    }
}
