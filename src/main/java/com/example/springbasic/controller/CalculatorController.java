package com.example.springbasic.controller;

import com.example.springbasic.service.CalculatorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculatorController {
    private final CalculatorService calculatorService;

    // Constructor injection
    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @GetMapping("/calc/add")
    public String add(int a, int b) {
        return calculatorService.add(a, b) + "";
    }

    @GetMapping("/calc/subtract")
    public String subtract(int a, int b) {
        return calculatorService.subtract(a, b) + "";
    }

}
