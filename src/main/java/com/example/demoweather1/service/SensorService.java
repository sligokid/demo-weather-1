package com.example.demoweather1.service;

import com.example.demoweather1.repository.SensorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SensorService {

    @Autowired
    private SensorRepository sensorRepository;

    public String register() {
        return sensorRepository.save();
    }



}
