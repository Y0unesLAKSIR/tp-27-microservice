package com.example.pricingservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class PricingServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(PricingServiceApplication.class, args);
    }
}

@RestController
class PricingController {
    @GetMapping("/api/prices/{bookId}")
    public double getPrice(@PathVariable Long bookId) {
        // Simple pricing logic - in a real app, this would come from a database
        return 10.0 + (bookId % 5) * 5; // Just an example price calculation
    }
}
