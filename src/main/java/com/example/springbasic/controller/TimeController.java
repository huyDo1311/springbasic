package com.example.springbasic.controller;

import com.example.springbasic.service.TimeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class TimeController {

    private final TimeService timeA;

    @Autowired
    private TimeController(TimeService timeServiceBean) {
        this.timeA = timeServiceBean;
    }

    @GetMapping("/time")
    public String getCurrentTime() {
        return timeA.getCurrentTime();
    }
}
