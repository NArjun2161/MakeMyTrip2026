package com.example.makemytrip2026.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FlightController {

    @GetMapping("/flight")
    public String flight() {
        return "Welcome to Flight Service";
    }
}