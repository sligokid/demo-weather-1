package com.example.demoweather1.service;

import com.example.demoweather1.repository.dto.SENSOR_TYPE;
import com.example.demoweather1.repository.dto.SensorDto;
import com.example.demoweather1.repository.entity.Sensor;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SensorServiceTest {

    @Test
    public void sameSensorOneEntry() {
        List<Sensor> sensors =  new ArrayList<>();
        sensors.add(new Sensor("111", SENSOR_TYPE.TEMPERATURE, 100, LocalDate.parse("2025-11-28")));
        SensorService sensorService = new SensorService();

        List<SensorDto> r = sensorService.getAverageMetricBySensorId("111", sensors);
        assertEquals("111", r.get(0).sid());
        assertEquals(100, r.get(0).value());
    }

    @Test
    public void sameSensorSameTypeTwoValues() {
        List<Sensor> sensors =  new ArrayList<>();
        sensors.add(new Sensor("100", SENSOR_TYPE.TEMPERATURE, 100, LocalDate.parse("2025-11-28")));
        sensors.add(new Sensor("100", SENSOR_TYPE.TEMPERATURE, 300, LocalDate.parse("2025-11-28")));

        SensorService sensorService = new SensorService();

        List<SensorDto> r = sensorService.getAverageMetricBySensorId("111", sensors);
        assertEquals(1, r.size());
        assertEquals("111", r.get(0).sid());
        assertEquals(200, r.get(0).value());
    }

    @Test
    public void sameSensorTwoTypesTwoValues() {
        List<Sensor> sensors =  new ArrayList<>();
        sensors.add(new Sensor("100", SENSOR_TYPE.TEMPERATURE, 100, LocalDate.parse("2025-11-28")));
        sensors.add(new Sensor("100", SENSOR_TYPE.HUMIDITY, 300, LocalDate.parse("2025-11-28")));

        SensorService sensorService = new SensorService();

        List<SensorDto> r = sensorService.getAverageMetricBySensorId("111", sensors);
        assertEquals(2, r.size());
        assertEquals("111", r.get(0).sid());
        assertEquals(300, r.get(0).value());

        assertEquals("111", r.get(1).sid());
        assertEquals(100, r.get(1).value());
    }

    @Test
    public void sameSensorTwoTypesThreeValues() {
        List<Sensor> sensors =  new ArrayList<>();
        sensors.add(new Sensor("100", SENSOR_TYPE.TEMPERATURE, 100, LocalDate.parse("2025-11-28")));
        sensors.add(new Sensor("100", SENSOR_TYPE.TEMPERATURE, 700, LocalDate.parse("2025-11-28")));
        sensors.add(new Sensor("100", SENSOR_TYPE.HUMIDITY, 300, LocalDate.parse("2025-11-28")));

        SensorService sensorService = new SensorService();

        List<SensorDto> r = sensorService.getAverageMetricBySensorId("111", sensors);
        assertEquals(2, r.size());
        assertEquals("111", r.get(0).sid());
        assertEquals(SENSOR_TYPE.TEMPERATURE, r.get(0).sensorType());
        assertEquals(400, r.get(0).value());

        assertEquals("111", r.get(1).sid());
        assertEquals(SENSOR_TYPE.HUMIDITY, r.get(1).sensorType());
        assertEquals(300, r.get(1).value());
    }

    @Test
    public void getAverageForAllOneEntry() {
        List<Sensor> sensors =  new ArrayList<>();
        sensors.add(new Sensor("111", SENSOR_TYPE.TEMPERATURE, 100, LocalDate.parse("2025-11-28")));
        SensorService sensorService = new SensorService();

        SensorDto r = sensorService.getAverageForAll(SENSOR_TYPE.TEMPERATURE, sensors);
        assertEquals("", r.sid());
        assertEquals( 100, r.value());
    }

    @Test
    public void getAverageForAllThreeEntry() {
        List<Sensor> sensors =  new ArrayList<>();
        sensors.add(new Sensor("111", SENSOR_TYPE.TEMPERATURE, 100, LocalDate.parse("2025-11-28")));
        sensors.add(new Sensor("111", SENSOR_TYPE.TEMPERATURE, 800, LocalDate.parse("2025-11-29")));

        SensorService sensorService = new SensorService();

        SensorDto r = sensorService.getAverageForAll(SENSOR_TYPE.TEMPERATURE, sensors);
        assertEquals("", r.sid());
        assertEquals( 450, r.value());
    }

}