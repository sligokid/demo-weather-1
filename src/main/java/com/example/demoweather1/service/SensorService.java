package com.example.demoweather1.service;

import com.example.demoweather1.repository.SensorRepository;
import com.example.demoweather1.repository.entity.Sensor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SensorService {

    @Autowired
    private SensorRepository sensorRepository;

    public Sensor register() {
        Sensor sensor = new Sensor();
        sensor.setSensorName("My Sensor");
        return sensorRepository.save(sensor);
    }



}
