package com.simulation.controller;

import com.simulation.annotations.SimpleGetMapping;
import com.simulation.annotations.SimpleRestController;

/**
 * This class simulates a controller. It is placed in a separate package
 * (com.simulation.controller) and is automatically discovered by the scanner.
 */
@SimpleRestController
public class MySimulatedController {

    private final String serviceName = "PackagedWebApp";

    /**
     * Route: GET /
     */
    @SimpleGetMapping("/")
    public String getHome() {
        return "Welcome to the " + serviceName + "!";
    }

    /**
     * Route: GET /api/user
     */
    @SimpleGetMapping("/api/user")
    public String getUserData() {
        return "User data retrieved successfully (ID: 42)";
    }
}