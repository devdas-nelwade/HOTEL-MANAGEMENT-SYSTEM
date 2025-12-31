package com.ey.Auth_service.controller;

import com.ey.Auth_service.DTO.LogInRequestDTO;
import com.ey.Auth_service.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LogInRequestDTO request) {
        String message = authService.login(request);
        return ResponseEntity.ok(message);
    }
}
