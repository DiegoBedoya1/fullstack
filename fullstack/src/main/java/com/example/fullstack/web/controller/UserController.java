package com.example.fullstack.web.controller;

import com.example.fullstack.Domain.DTO.User;
import com.example.fullstack.Domain.Service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
@AllArgsConstructor
public class UserController {

    private final UserService service;

    @PostMapping("/new")
    public ResponseEntity<User> create(@Valid @RequestBody User user){
        System.out.println("========== LLEGÓ AL CONTROLADOR ==========");
        return ResponseEntity.ok(service.create(user));
    }
}
