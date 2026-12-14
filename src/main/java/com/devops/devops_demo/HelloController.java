package com.devops.devops_demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // Welcome endpoint
    @GetMapping("/")
    public String home() {
        return "Hello DevOps! My Spring Boot application is running.";
    }

    // Application status endpoint
    @GetMapping("/api/status")
    public String status() {
        return "Application is running successfully!";
    }

    // Addition endpoint
    @GetMapping("/api/add")
    public int add(@RequestParam int a, @RequestParam int b) {
        return a + b;
    }
}
