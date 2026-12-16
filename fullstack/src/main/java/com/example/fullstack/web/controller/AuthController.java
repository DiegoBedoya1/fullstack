package com.example.fullstack.web.controller;

import com.example.fullstack.Domain.DTO.AuthResponse;
import com.example.fullstack.Domain.DTO.LoginRequest;
import com.example.fullstack.Domain.Service.AuthService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {

    private final AuthService service;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login( @Valid  @RequestBody LoginRequest request){
        return ResponseEntity.ok(service.login(request));
    }
}
