package com.example.demoweather1.repository.entity;

import com.example.demoweather1.repository.dto.SENSOR_TYPE;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Sensor {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String sensorId;

    @Enumerated(EnumType.STRING)
    private SENSOR_TYPE sensorType;

    private double value;

    private LocalDate date;

    public Sensor() {
    }

    public Sensor(String sensorId, SENSOR_TYPE sensorType, double value, LocalDate date) {
        this.sensorId = sensorId;
        this.sensorType = sensorType;
        this.value = value;
        this.date = date;
    }

    public double getValue() {
        return value;
    }

    public SENSOR_TYPE getSensorType() {
        return sensorType;
    }
}

