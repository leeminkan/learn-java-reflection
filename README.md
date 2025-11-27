Java Reflection: Simplified Spring Boot Core

This project is a highly simplified, multi-file simulation of Spring Boot's core routing and dependency injection mechanism, demonstrating how the framework uses Java Reflection to automatically discover, configure, and execute controller methods.

The simulation illustrates the process without relying on the Spring framework itself.

🔑 Core Concepts Simulated

The project demonstrates three phases essential to Spring Boot startup and operation:

Component Scanning (Discovery): The SimpleSpringCore searches for classes within the base package (com.simulation) annotated with @SimpleRestController.

Handler Mapping (Registration): Using Reflection, the core reads the @SimpleGetMapping annotations on methods to build an internal map of URL paths to Java methods.

Request Invocation (Execution): The simulateRequest method uses Method.invoke() to dynamically execute the mapped controller method when a URL is requested.

📁 Project Structure

The project is structured using standard Java packages, mirroring a real Spring Boot application:

src/main/java/
├── com/
│   └── simulation/
│       ├── app/
│       │   └── Application.java            <-- Main Entry Point & Base Package
│       ├── annotations/
│       │   ├── SimpleSpringBootApplication.java
│       │   ├── SimpleRestController.java   <-- Framework Metadata
│       │   └── SimpleGetMapping.java
│       ├── controller/
│       │   └── MySimulatedController.java  <-- The Discovered Component
│       └── framework/
│           └── SimpleSpringCore.java       <-- The Scanner/Dispatcher Logic



▶️ How to Run

Ensure all files are correctly placed in the corresponding package structure under src/main/java/.

Compile the Java files.

Run the main class: com.simulation.app.Application.

Expected Output

The console output will clearly show the two distinct phases:

Startup Phase: Classes are scanned, methods are reflected, and routes are registered.

Runtime Phase: Simulated requests look up handlers and execute methods dynamically.

--- PHASE 1 & 2: DISCOVERY AND MAPPING (Application Startup) ---
-> Scanning classes starting from base package: com.simulation
-> Successfully discovered and loaded class: com.simulation.controller.MySimulatedController
-> Found Controller: MySimulatedController
Registered Route: GET /api/user -> getUserData()
Registered Route: GET / -> getHome()

--- MAPPING COMPLETE. System is ready to handle requests. ---

--- PHASE 3: INVOCATION (Simulated Request: GET /) ---
Successfully Invoked Method: getHome
--- HTTP Response Body ---
Welcome to the PackagedWebApp!
# ... (rest of the simulated requests)



🛠️ Reflection Highlights

Class.forName(): Used by the scanner to load class files found in the classpath.

isAnnotationPresent(): Used to check for @SimpleRestController and @SimpleGetMapping.

getAnnotation().value(): Used to extract the string path (e.g., /api/user).

getDeclaredConstructor().newInstance(): Used to create the Controller instance (the Spring "Bean").

Method.invoke(): The core mechanism used to call the registered method dynamically when a request hits the simulated server.