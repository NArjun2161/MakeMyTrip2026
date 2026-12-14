package com.example.makemytrip2026;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController {

    @GetMapping("/payment")
    public String payment() {
        return "Welcome to payment Service";
    }
}