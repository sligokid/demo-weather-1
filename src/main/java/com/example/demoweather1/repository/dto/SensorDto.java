package com.example.demoweather1.repository.dto;

import java.time.LocalDate;

public record SensorDto(String sid, String sensorType, double value, LocalDate date) {
}
