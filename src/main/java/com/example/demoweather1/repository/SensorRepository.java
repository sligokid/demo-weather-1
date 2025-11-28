package com.example.demoweather1.repository;

import com.example.demoweather1.repository.dto.SENSOR_TYPE;
import com.example.demoweather1.repository.entity.Sensor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface SensorRepository
        extends CrudRepository<Sensor, Long> {

    List<Sensor> findBySensorIdAndDateBetween(String sensorId, LocalDate from, LocalDate to);

    List<Sensor> findBySensorTypeAndDateBetween(SENSOR_TYPE sensorType, LocalDate from, LocalDate to);
}

