package com.harsh.shoppinservicems.controllers;


import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/shopping")
@RequiredArgsConstructor
public class ShoppingController {

    private final RestTemplate restTemplate;

    @GetMapping("/bill/name")
    @CircuitBreaker(name = "billingService", fallbackMethod = "billingFallback")
    public String bill(@RequestParam String name) {

        String url = "http://BILLINGSERVICEMS/billing-api/" + name.trim();

        return restTemplate.getForObject(url, String.class);
    }

    // fallback method
    public String billingFallback(String name, Throwable ex) {
        return "Billing Service is DOWN (Eureka + CircuitBreaker fallback) for user: " + name;
    }
}

