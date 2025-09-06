package com.example.springbasic.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SumController {
    @GetMapping("/sum")
    public String sum(@RequestParam int a, @RequestParam int b) {
        return (a + b) + "";
    }
}
