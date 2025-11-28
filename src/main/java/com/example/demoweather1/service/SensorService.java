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

    public SensorDto sensor(String sensorId, LocalDate from, LocalDate to) {
        return getAverageMetricBySensor(sensorId, from, to);
    }

    private SensorDto getAverageMetricBySensor(String sensorId, LocalDate from, LocalDate to) {
        List<Sensor> sensors = sensorRepository.findBySensorIdAndDateBetween(sensorId, from, to);
        double total = 0;
        SENSOR_TYPE sensorType = null;
        for (Sensor sensor : sensors) {
            sensorType = sensor.getSensorType();
            total += sensor.getValue();
        }
        double average = total / sensors.size();
        return new SensorDto(sensorId, sensorType, average);
    }

    public SensorDto metric(SENSOR_TYPE type, LocalDate from, LocalDate to) {
        double average = getAverageValueByType(type, from, to);
        return new SensorDto("", type, average);
    }

    private double getAverageValueByType(SENSOR_TYPE type, LocalDate from, LocalDate to) {
        List<Sensor> sensors = sensorRepository.findBySensorTypeAndDateBetween(type, from, to);
        double total = 0;
        for (Sensor sensor : sensors) {
            total += sensor.getValue();
        }
        return total / sensors.size();
    }


}
