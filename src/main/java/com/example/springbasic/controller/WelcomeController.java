package com.example.springbasic.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {
    @GetMapping("/welcome/{username}")
    public String welcome(
            @PathVariable String username,         // lấy từ URL path
            @RequestParam String lang              // lấy từ query param
    ) {
        if ("en".equalsIgnoreCase(lang)) {
            return "Hello, " + username;
        } else if ("vi".equalsIgnoreCase(lang)) {
            return "Xin chào, " + username;
        } else {
            return "Unsupported language!";
        }
    }
}
