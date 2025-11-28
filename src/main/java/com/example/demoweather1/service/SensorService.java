package com.example.demoweather1.service;

import com.example.demoweather1.repository.SensorRepository;
import com.example.demoweather1.repository.dto.SensorDto;
import com.example.demoweather1.repository.entity.Sensor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class SensorService {

    @Autowired
    private SensorRepository sensorRepository;

    public SensorDto register(SensorDto sensorDto) {
        Sensor sensor = new Sensor(sensorDto.sid(), sensorDto.sensorType(), sensorDto.value(), LocalDate.now());
        sensorRepository.save(sensor);
        return sensorDto;
    }

}
