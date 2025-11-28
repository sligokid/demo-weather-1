package com.example.demoweather1.repository;

import com.example.demoweather1.repository.entity.Sensor;
import org.springframework.stereotype.Repository;

@Repository
public class SensorRepository {

    public String save(Sensor sensor) {
        // save
        return "Register";
    }
}
