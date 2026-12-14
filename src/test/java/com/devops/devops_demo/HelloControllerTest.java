package com.devops.devops_demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HelloControllerTest {

    private final HelloController controller = new HelloController();

    @Test
    void testHomeEndpoint() {
        assertEquals(
                "Hello DevOps! My Spring Boot application is running.",
                controller.home()
        );
    }

    @Test
    void testStatusEndpoint() {
        assertEquals(
                "Application is running successfully!",
                controller.status()
        );
    }

    @Test
    void testAdditionEndpoint() {
        assertEquals(8, controller.add(5, 3));
    }
}
