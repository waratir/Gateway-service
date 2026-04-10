package com.gateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/fallback")
public class FallbackController {

    @GetMapping("/users")
    public Map<String, String> userServiceFallback() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "DOWN");
        response.put("message", "User Service is temporarily unavailable. Please try again later.");
        response.put("timestamp", String.valueOf(System.currentTimeMillis()));
        return response;
    }

    @GetMapping("/notifications")
    public Map<String, String> notificationServiceFallback() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "DOWN");
        response.put("message", "Notification Service is temporarily unavailable. Please try again later.");
        response.put("timestamp", String.valueOf(System.currentTimeMillis()));
        return response;
    }
}
