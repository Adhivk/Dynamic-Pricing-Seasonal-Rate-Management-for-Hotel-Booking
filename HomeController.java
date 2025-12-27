package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    
    @GetMapping("/")
    public String home() {
        return "Hotel Management System API is running! Available endpoints: /api/guests, /api/bookings, /api/rooms, /api/payments, /api/room-categories";
    }
    
    @GetMapping("/health")
    public String health() {
        return "Application is healthy!";
    }
}