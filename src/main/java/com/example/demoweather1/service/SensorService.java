package com.example.demoweather1.service;

import com.example.demoweather1.repository.SensorRepository;
import com.example.demoweather1.repository.dto.SENSOR_TYPE;
import com.example.demoweather1.repository.dto.SensorDto;
import com.example.demoweather1.repository.entity.Sensor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SensorService {

    @Autowired
    private SensorRepository sensorRepository;

    public SensorDto register(SensorDto sensorDto) {
        Sensor sensor = new Sensor(sensorDto.sid(), sensorDto.sensorType(), sensorDto.value(), LocalDate.now());
        sensorRepository.save(sensor);
        return sensorDto;
    }

    public SensorDto report() {
        List<Sensor> sensors = (List<Sensor>) sensorRepository.findAll();
        double total = 0;
        for (Sensor sensor : sensors) {
            System.out.println(sensor);
            total += sensor.getValue();
        }
        double average = total / sensors.size();
        SensorDto dto = new SensorDto("sensorid", SENSOR_TYPE.TEMPERATURE, average);
        return dto;
    }
}
