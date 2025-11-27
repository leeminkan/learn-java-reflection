package com.simulation.app;

import com.simulation.annotations.SimpleSpringBootApplication;
import com.simulation.framework.SimpleSpringCore;

/**
 * This is the main class, analogous to the Spring Boot App.java.
 * It lives in the com.simulation.app package, establishing the base for scanning.
 */
@SimpleSpringBootApplication
public class Application {

    public static void main(String[] args) {
        SimpleSpringCore core = new SimpleSpringCore();

        try {
            // 1. The framework starts, using the 'Application.class' to define the base package for scanning.
            core.runComponentScanner(Application.class);

            // --- 2. Invocation Phase (Simulated Requests) ---
            core.simulateRequest("/");
            core.simulateRequest("/api/user");
            core.simulateRequest("/api/admin");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}