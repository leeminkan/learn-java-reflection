package com.simulation.framework;

import com.simulation.annotations.SimpleGetMapping;
import com.simulation.annotations.SimpleRestController;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * This class simulates the core Spring framework logic, including Component Scanning
 * and the DispatcherServlet's Handler Mapping.
 */
public class SimpleSpringCore {

    // Maps URL path (String) to a Handler object (Controller instance + Method reference)
    private final Map<String, Handler> handlerMapping = new HashMap<>();

    // Internal class to hold the controller instance and the method reference
    private static class Handler {
        final Object controllerInstance;
        final Method method;

        Handler(Object instance, Method method) {
            this.controllerInstance = instance;
            this.method = method;
        }
    }

    /**
     * Simulation of Class Path Scanning.
     * In a real application, the scanner iterates through the file system
     * to find .class files, then loads them into the JVM.
     * * Here, we simulate finding the controller in a sub-package by using its
     * fully qualified name (com.simulation.controller.MySimulatedController).
     */
    private Set<Class<?>> findCandidateControllers(String basePackage) throws ClassNotFoundException {
        System.out.println("-> Scanning classes starting from base package: " + basePackage);

        Set<Class<?>> candidates = new HashSet<>();

        // This simulates the crucial step: loading the discovered class into the JVM
        // using its full name, allowing Reflection to inspect it.
        // It demonstrates that the scanner found the controller in a SUB-PACKAGE.
        String fqcn = "com.simulation.controller.MySimulatedController";

        System.out.println("-> Successfully discovered and loaded class: " + fqcn);
        candidates.add(Class.forName(fqcn));

        return candidates;
    }

    /**
     * Phase 1 & 2: DISCOVERY and MAPPING (Application Startup)
     */
    public void runComponentScanner(Class<?> applicationClass) throws Exception {
        System.out.println("--- PHASE 1 & 2: DISCOVERY AND MAPPING (Application Startup) ---");

        // 1. Determine the base package (e.g., "com.simulation.app" -> "com.simulation")
        String basePackage = applicationClass.getPackageName().substring(0, applicationClass.getPackageName().lastIndexOf("."));

        // 2. Find all class candidates within that package (Simulated File System Search)
        Set<Class<?>> controllerCandidates = findCandidateControllers(basePackage);

        for (Class<?> controllerClass : controllerCandidates) {

            // 3. REFLECTION DISCOVERY: Check if the candidate class has the stereotype annotation
            if (controllerClass.isAnnotationPresent(SimpleRestController.class)) {

                System.out.println("-> Found Controller: " + controllerClass.getSimpleName());

                // 4. REFLECTION INSTANTIATION: Create a single instance (the Spring Bean)
                Object controllerInstance = controllerClass.getDeclaredConstructor().newInstance();

                // 5. REFLECTION MAPPING: Iterate through all methods to find the routes
                for (Method method : controllerClass.getDeclaredMethods()) {
                    if (method.isAnnotationPresent(SimpleGetMapping.class)) {

                        // Use Reflection to extract the URL path
                        String path = method.getAnnotation(SimpleGetMapping.class).value();

                        // Register the mapping
                        handlerMapping.put(path, new Handler(controllerInstance, method));

                        System.out.println("  Registered Route: GET " + path + " -> " + method.getName() + "()");
                    }
                }
            }
        }
        System.out.println("\n--- MAPPING COMPLETE. System is ready to handle requests. ---");
    }

    /**
         * Phase 3: INVOCATION (DispatcherServlet Simulation)
     */
    public void simulateRequest(String urlPath) throws Exception {
        System.out.println("\n--- PHASE 3: INVOCATION (Simulated Request: GET " + urlPath + ") ---");

        Handler handler = handlerMapping.get(urlPath);

        if (handler == null) {
            System.out.println("Error: 404 NOT FOUND. No handler mapped for path: " + urlPath);
            return;
        }

        // Use Method.invoke() to execute the controller method
        Object result = handler.method.invoke(handler.controllerInstance);

        System.out.println("Successfully Invoked Method: " + handler.method.getName());
        System.out.println("--- HTTP Response Body ---\n" + result);
    }
}