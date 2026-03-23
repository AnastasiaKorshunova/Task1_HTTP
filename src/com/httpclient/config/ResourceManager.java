package com.httpclient.config;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Manages different API resources and their configurations.
 * Allows switching between different endpoints at runtime.
 */
public class ResourceManager {
    private static final String BASE_URL = "https://jsonplaceholder.typicode.com";
    private final Map<String, String> resources;
    private String currentResource;

    public ResourceManager() {
        this.resources = new HashMap<>();
        initializeResources();
        this.currentResource = "todos"; // Default resource
    }

    /**
     * Initializes the available resources and their endpoints.
     */
    private void initializeResources() {
        resources.put("todos", BASE_URL + "/todos");
        resources.put("posts", BASE_URL + "/posts");
        resources.put("users", BASE_URL + "/users");
        resources.put("comments", BASE_URL + "/comments");
        resources.put("albums", BASE_URL + "/albums");
        resources.put("photos", BASE_URL + "/photos");
    }

    /**
     * Sets the current resource to use.
     *
     * @param resourceName the name of the resource
     * @return true if resource exists and was set, false otherwise
     */
    public boolean setCurrentResource(String resourceName) {
        if (resources.containsKey(resourceName.toLowerCase())) {
            this.currentResource = resourceName.toLowerCase();
            return true;
        }
        return false;
    }

    /**
     * Gets the URL for the current resource.
     *
     * @return the current resource URL
     */
    public String getCurrentResourceUrl() {
        return resources.get(currentResource);
    }

    /**
     * Gets the name of the current resource.
     *
     * @return the current resource name
     */
    public String getCurrentResourceName() {
        return currentResource;
    }

    /**
     * Gets all available resource names.
     *
     * @return set of available resource names
     */
    public Set<String> getAvailableResources() {
        return resources.keySet();
    }

    /**
     * Gets the base URL for the API.
     *
     * @return the base URL
     */
    public String getBaseUrl() {
        return BASE_URL;
    }
}
