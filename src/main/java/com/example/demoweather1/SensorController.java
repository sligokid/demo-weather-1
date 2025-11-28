package com.example.demoweather1;

import com.example.demoweather1.repository.dto.ResponseDto;
import com.example.demoweather1.repository.dto.SENSOR_TYPE;
import com.example.demoweather1.repository.dto.SensorDto;
import com.example.demoweather1.service.SensorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;


@RestController
public class SensorController {

    @Autowired
    private SensorService sensorService;

    @PostMapping("/register")
    public SensorDto register(SensorDto sensorDto) {
        return sensorService.register(sensorDto);
    }

    @GetMapping("/sensor")
    public List<ResponseDto> averageMetricForSensor(@RequestParam("sensorId") String sensorId, @RequestParam("from") LocalDate from, @RequestParam("to") LocalDate to) {
        return sensorService.sensor(sensorId, from, to);
    }

    @GetMapping("/metric")
    public ResponseDto averageMetricAllSensors(@RequestParam("type") SENSOR_TYPE type, @RequestParam("from") LocalDate from, @RequestParam("to") LocalDate to) {
        return sensorService.metric(type, from, to);
    }


}
