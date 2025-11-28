package com.example.demoweather1.service;

import com.example.demoweather1.repository.SensorRepository;
import com.example.demoweather1.repository.dto.SENSOR_TYPE;
import com.example.demoweather1.repository.dto.SensorDto;
import com.example.demoweather1.repository.entity.Sensor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SensorService {

    @Autowired
    private SensorRepository sensorRepository;

    public SensorDto register(SensorDto sensorDto) {
        Sensor sensor = new Sensor(sensorDto.sid(), sensorDto.sensorType(), sensorDto.value(), LocalDate.now());
        sensorRepository.save(sensor);
        return sensorDto;
    }

    public List<SensorDto> sensor(String sensorId, LocalDate from, LocalDate to) {
        List<Sensor> sensors = sensorRepository.findBySensorIdAndDateBetween(sensorId, from, to);
        return getAverageMetricBySensorId(sensorId, sensors);
    }

    List<SensorDto> getAverageMetricBySensorId(String sensorId, List<Sensor> sensors) {
        Map<SENSOR_TYPE, List<Sensor>> typeToSensor = new HashMap<>();
        List<SensorDto> sensorDtos = new ArrayList<>();
        
        for (Sensor sensor : sensors) {
            SENSOR_TYPE sensorType = sensor.getSensorType();
            List<Sensor> sensorsByType = typeToSensor.getOrDefault(sensorType, new ArrayList<>());
            sensorsByType.add(sensor);
            typeToSensor.put(sensorType, sensorsByType);
        }
        
        for (Map.Entry<SENSOR_TYPE, List<Sensor>> entry : typeToSensor.entrySet()) {
            double total = 0;
            for (Sensor sensor : entry.getValue()) {
                total += sensor.getValue();
            }
            SensorDto dto = new SensorDto(sensorId, entry.getKey(), total / entry.getValue().size());
            sensorDtos.add(dto);
        }
        return sensorDtos;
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
