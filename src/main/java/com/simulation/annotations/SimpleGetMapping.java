package com.simulation.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Simulates Spring's @GetMapping.
 * Maps a method to a specific GET request path.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface SimpleGetMapping {
    String value(); // Holds the URL path, e.g., "/"
}