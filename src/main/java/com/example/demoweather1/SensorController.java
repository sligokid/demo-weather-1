package com.example.demoweather1;

import com.example.demoweather1.repository.dto.SensorDto;
import com.example.demoweather1.repository.entity.Sensor;
import com.example.demoweather1.service.SensorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class SensorController {

    @Autowired
    private SensorService sensorService;

    @PostMapping("/register")
    public SensorDto register(SensorDto sensorDto) {
        return sensorService.register(sensorDto);
    }

    @GetMapping("/report")
    public SensorDto report(@RequestParam("sid") String sensorid) {
        return sensorService.report(sensorid);
    }

}
