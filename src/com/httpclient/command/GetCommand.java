package com.httpclient.command;

import com.httpclient.config.ResourceManager;
import com.httpclient.handler.ResponseHandler;
import com.httpclient.service.HttpClientService;

import java.net.http.HttpResponse;
import java.util.Scanner;

/**
 * Command to retrieve a single resource by ID.
 */
public class GetCommand implements Command {
    private final HttpClientService httpClientService;
    private final ResponseHandler responseHandler;
    private final ResourceManager resourceManager;
    private final String id;

    public GetCommand(HttpClientService httpClientService,
                      ResponseHandler responseHandler,
                      ResourceManager resourceManager,
                      String id) {
        this.httpClientService = httpClientService;
        this.responseHandler = responseHandler;
        this.resourceManager = resourceManager;
        this.id = id;
    }

    @Override
    public void execute() {
        try {
            if (id == null || id.trim().isEmpty()) {
                System.err.println("Error: ID is required for GET command. Usage: get <id>");
                return;
            }

            String url = resourceManager.getCurrentResourceUrl() + "/" + id;
            System.out.println("Fetching " + resourceManager.getCurrentResourceName() + " with ID: " + id + "...");

            HttpResponse<String> response = httpClientService.sendGetRequest(url);
            responseHandler.displayResponse(response);
        } catch (Exception e) {
            System.err.println("Error executing GET request: " + e.getMessage());
        }
    }
}
