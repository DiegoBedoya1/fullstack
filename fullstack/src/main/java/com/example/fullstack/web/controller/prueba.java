package com.example.fullstack.web.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class prueba {

    @GetMapping
    public String prueba(){
        return "hola";
    }
}
