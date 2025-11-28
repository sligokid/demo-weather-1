package com.example.demoweather1.repository.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Sensor {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String sensorId;

    private String sensorType;

    private long value;

    public Sensor() {
    }

    public Sensor(String sensorId, String sensorType, long value) {
        this.sensorId = sensorId;
        this.sensorType = sensorType;
        this.value = value;
    }

}

