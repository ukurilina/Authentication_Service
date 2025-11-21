package com.example.authservice.controller;

import com.example.authservice.service.UserService;
import com.example.authservice.entity.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;

    @GetMapping("/users")
    public ResponseEntity<List<UserEntity>> getAllUsers() {
        List<UserEntity> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<UserEntity> getUserById(@PathVariable Long userId) {
        UserEntity user = userService.getUserById(userId);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/users/{userId}/activate")
    public ResponseEntity<UserEntity> activateUser(@PathVariable Long userId) {
        UserEntity user = userService.activateUser(userId);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/users/{userId}/deactivate")
    public ResponseEntity<UserEntity> deactivateUser(@PathVariable Long userId) {
        UserEntity user = userService.deactivateUser(userId);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/items")
    public ResponseEntity<Map<String, String>> getAllItems() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Get all items - ADMIN ONLY");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/items")
    public ResponseEntity<Map<String, String>> addItem() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Add item - ADMIN ONLY");
        return ResponseEntity.ok(response);
    }

    @PutMapping("/items/{id}")
    public ResponseEntity<Map<String, String>> updateItem(@PathVariable Long id) {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Update item - ADMIN ONLY");
        response.put("itemId", id.toString());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/items/{id}")
    public ResponseEntity<Map<String, String>> deleteItem(@PathVariable Long id) {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Delete item - ADMIN ONLY");
        response.put("itemId", id.toString());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/orders")
    public ResponseEntity<Map<String, String>> getAllOrders() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Get all orders - ADMIN ONLY");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/cards")
    public ResponseEntity<Map<String, String>> getAllCards() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Get all cards - ADMIN ONLY");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/payments")
    public ResponseEntity<Map<String, String>> getAllPayments() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Get all payments - ADMIN ONLY");
        return ResponseEntity.ok(response);
    }
}