package com.example.fullstack.web;

import java.util.List;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.fullstack.Domain.DTO.Product;
import com.example.fullstack.Domain.Service.ProductService;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;


import lombok.AllArgsConstructor;

@RestController 
@RequestMapping("/products")
@SecurityRequirement(name = "Bearer Authentication")
@AllArgsConstructor 
public class ProductController {

    private final ProductService service;

    @GetMapping("/all")
    public ResponseEntity<List<Product>> showAll(){
        return ResponseEntity.ok(service.showAll());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/new")
    public ResponseEntity<Product> create(@Valid @RequestBody Product product){
        return ResponseEntity.ok(service.create(product));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> showOne(@PathVariable Long id){
        return ResponseEntity.ok(service.showOne(id));
    }
}
