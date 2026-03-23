package com.httpclient.command;

import com.httpclient.config.ResourceManager;
import com.httpclient.handler.ResponseHandler;
import com.httpclient.service.HttpClientService;

import java.net.http.HttpResponse;

/**
 * Command to retrieve all resources from the API.
 */
public class GetAllCommand implements Command {
    private final HttpClientService httpClientService;
    private final ResponseHandler responseHandler;
    private final ResourceManager resourceManager;

    public GetAllCommand(HttpClientService httpClientService,
                         ResponseHandler responseHandler,
                         ResourceManager resourceManager) {
        this.httpClientService = httpClientService;
        this.responseHandler = responseHandler;
        this.resourceManager = resourceManager;
    }

    @Override
    public void execute() {
        try {
            String url = resourceManager.getCurrentResourceUrl();
            System.out.println("Fetching all " + resourceManager.getCurrentResourceName() + "...");

            HttpResponse<String> response = httpClientService.sendGetAllRequest(url);
            responseHandler.displayResponse(response);
        } catch (Exception e) {
            System.err.println("Error executing GET-ALL request: " + e.getMessage());
        }
    }
}
