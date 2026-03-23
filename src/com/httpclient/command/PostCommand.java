package com.httpclient.command;

import com.httpclient.config.ResourceManager;
import com.httpclient.handler.ResponseHandler;
import com.httpclient.service.HttpClientService;

import java.net.http.HttpResponse;
import java.util.Scanner;

/**
 * Command to create a new resource via POST request.
 */
public class PostCommand implements Command {
    private final HttpClientService httpClientService;
    private final ResponseHandler responseHandler;
    private final ResourceManager resourceManager;
    private final Scanner scanner;

    public PostCommand(HttpClientService httpClientService,
                       ResponseHandler responseHandler,
                       ResourceManager resourceManager,
                       Scanner scanner) {
        this.httpClientService = httpClientService;
        this.responseHandler = responseHandler;
        this.resourceManager = resourceManager;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        try {
            String url = resourceManager.getCurrentResourceUrl();
            System.out.println("Creating new " + resourceManager.getCurrentResourceName() + "...");

            String jsonBody = promptForData();
            if (jsonBody == null) {
                System.out.println("Operation cancelled.");
                return;
            }

            HttpResponse<String> response = httpClientService.sendPostRequest(url, jsonBody);
            responseHandler.displayResponse(response);
        } catch (Exception e) {
            System.err.println("Error executing POST request: " + e.getMessage());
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

        return String.format("{\"userId\": %s, \"title\": \"%s\", \"completed\": %s}",
                userId, title.replace("\"", "\\\""), completed);
    }

    private String promptForPost() {
        System.out.print("Enter userId: ");
        String userId = scanner.nextLine();
        System.out.print("Enter title: ");
        String title = scanner.nextLine();
        System.out.print("Enter body: ");
        String body = scanner.nextLine();

        return String.format("{\"userId\": %s, \"title\": \"%s\", \"body\": \"%s\"}",
                userId, title.replace("\"", "\\\""), body.replace("\"", "\\\""));
    }

    private String promptForUser() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        return String.format("{\"name\": \"%s\", \"username\": \"%s\", \"email\": \"%s\"}",
                name.replace("\"", "\\\""), username.replace("\"", "\\\""), email.replace("\"", "\\\""));
    }
}
