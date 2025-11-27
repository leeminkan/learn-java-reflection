package com.simulation.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Simulates Spring's @SpringBootApplication.
 * This annotation is public and must be in its own file.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface SimpleSpringBootApplication {
    // This meta-annotation implicitly triggers component scanning.
}