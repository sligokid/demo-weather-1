package com.example.demoweather1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class SensorController {

    @GetMapping("/register")
    public String register() {
        return "register";
    }

}
