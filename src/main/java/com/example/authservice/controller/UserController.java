package com.example.authservice.controller;

import com.example.authservice.entity.UserEntity;
import com.example.authservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/profile/{userId}")
    public ResponseEntity<UserEntity> getUserProfile(@PathVariable Long userId) {
        UserEntity user = userService.getUserProfile(userId);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/{userId}/cards")
    public ResponseEntity<String> getUserCards(@PathVariable Long userId) {
        return ResponseEntity.ok("User cards");
    }

    @GetMapping("/{userId}/orders")
    public ResponseEntity<String> getUserOrders(@PathVariable Long userId) {
        return ResponseEntity.ok("User orders");
    }

    @GetMapping("/{userId}/payments")
    public ResponseEntity<String> getUserPayments(@PathVariable Long userId) {
        return ResponseEntity.ok("User payments");
    }
}