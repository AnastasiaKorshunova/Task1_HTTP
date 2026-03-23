package com.httpclient.handler;

import com.httpclient.service.JsonService;

import java.net.http.HttpResponse;

/**
 * Handler class for formatting and displaying HTTP responses.
 */
public class ResponseHandler {
    private final JsonService jsonService;

    public ResponseHandler(JsonService jsonService) {
        this.jsonService = jsonService;
    }

    /**
     * Displays the HTTP response in a formatted manner.
     *
     * @param response the HTTP response to display
     */
    public void displayResponse(HttpResponse<String> response) {
        if (response == null) {
            System.out.println("No response received.");
            return;
        }

        System.out.println("\n========== Response ==========");
        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Status: " + getStatusMessage(response.statusCode()));
        System.out.println("\nResponse Body:");

        String body = response.body();
        if (body == null || body.trim().isEmpty() || body.equals("{}")) {
            System.out.println("(empty)");
        } else {
            // Pretty print JSON if possible
            String prettyJson = jsonService.prettyPrint(body);
            System.out.println(prettyJson);
        }
        System.out.println("==============================\n");
    }

    /**
     * Returns a human-readable message for the HTTP status code.
     *
     * @param statusCode the HTTP status code
     * @return status message string
     */
    private String getStatusMessage(int statusCode) {
        if (statusCode >= 200 && statusCode < 300) {
            return "Success";
        } else if (statusCode >= 300 && statusCode < 400) {
            return "Redirection";
        } else if (statusCode >= 400 && statusCode < 500) {
            return "Client Error";
        } else if (statusCode >= 500) {
            return "Server Error";
        }
        return "Unknown";
    }
}
