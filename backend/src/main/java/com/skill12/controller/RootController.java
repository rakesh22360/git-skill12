package com.skill12.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RootController {

    @GetMapping("/")
    public ResponseEntity<Map<String, String>> root() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Student Management System API");
        response.put("description", "This is the backend REST API");
        response.put("frontend_url", "http://localhost:5173");
        response.put("api_docs", "Visit /students endpoint for CRUD operations");
        response.put("endpoints", "GET /students, POST /students, PUT /students/{id}, DELETE /students/{id}");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "Backend is running successfully!");
        return ResponseEntity.ok(response);
    }
}
