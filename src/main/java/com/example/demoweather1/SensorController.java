package com.example.demoweather1;

import com.example.demoweather1.service.SensorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class SensorController {

    @Autowired
    private SensorService sensorService;

    @GetMapping("/register")
    public String register() {
        return sensorService.register();
    }

}
