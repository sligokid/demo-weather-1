package com.example.demoweather1.repository.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Sensor {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String sensorId;

    private String sensorType;

    private double value;

    private LocalDate date;

    public Sensor() {
    }

    public Sensor(String sensorId, String sensorType, double value, LocalDate date) {
        this.sensorId = sensorId;
        this.sensorType = sensorType;
        this.value = value;
        this.date = date;
    }

}

