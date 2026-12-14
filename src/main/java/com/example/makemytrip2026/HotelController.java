package com.example.makemytrip2026;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HotelController {

    @GetMapping("/hotel")
    public String hotel() {
        return "Welcome to Hotel Service";
    }
}