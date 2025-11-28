package com.example.demoweather1.repository;

import com.example.demoweather1.repository.entity.Sensor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SensorRepository
        extends CrudRepository<Sensor, Long> {
}

