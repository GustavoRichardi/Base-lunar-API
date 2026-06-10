package com.lunarbase.service;

import com.lunarbase.exception.ResourceNotFoundException;
import com.lunarbase.model.Sensor;
import com.lunarbase.model.SensorStatus;
import com.lunarbase.repository.SensorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class SensorService {

    private final SensorRepository sensorRepository;

    public SensorService(SensorRepository sensorRepository) {
        this.sensorRepository = sensorRepository;
    }

    @Transactional
    public Sensor createSensor(Sensor sensor) {
        return sensorRepository.save(sensor);
    }

    public List<Sensor> getAllSensors() {
        return sensorRepository.findAll();
    }

    public Sensor getSensorById(UUID id) {
        return sensorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sensor", id.toString()));
    }

    public Sensor getSensorByCode(String code) {
        return sensorRepository.findBySensorCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Sensor", code));
    }

    @Transactional
    public Sensor updateSensor(UUID id, Sensor data) {
        Sensor sensor = getSensorById(id);
        sensor.setSensorCode(data.getSensorCode());
        sensor.setSensorType(data.getSensorType());
        sensor.setLocation(data.getLocation());
        sensor.setCurrentValue(data.getCurrentValue());
        sensor.setUnit(data.getUnit());
        sensor.setMinThreshold(data.getMinThreshold());
        sensor.setMaxThreshold(data.getMaxThreshold());
        sensor.setBatteryLevel(data.getBatteryLevel());
        sensor.setLastReadingTime(data.getLastReadingTime());
        sensor.setStatus(data.getStatus());
        return sensorRepository.save(sensor);
    }

    @Transactional
    public void deleteSensor(UUID id) {
        Sensor sensor = getSensorById(id);
        sensorRepository.delete(sensor);
    }

    public List<Sensor> findOfflineSensors(int minutes) {
        LocalDateTime threshold = LocalDateTime.now().minusMinutes(minutes);
        return sensorRepository.findOfflineSensorsNotReportingSince(SensorStatus.OFFLINE, threshold);
    }

    public List<Sensor> findSensorsWithLowBattery(BigDecimal threshold) {
        return sensorRepository.findSensorsBelowBatteryThreshold(threshold);
    }

    public List<Sensor> findSensorsWithAnomalies(String type, BigDecimal maxThreshold) {
        return sensorRepository.findSensorsExceedingThreshold(type, maxThreshold);
    }

    public List<Sensor> getSensorsByStatus(SensorStatus status) {
        return sensorRepository.findByStatus(status);
    }

    public List<Sensor> getSensorsByLocation(String location) {
        return sensorRepository.findAll().stream()
                .filter(s -> location.equals(s.getLocation()))
                .toList();
    }

    public long countActiveSensorsInLocation(String location) {
        return sensorRepository.countByLocationAndStatus(location, SensorStatus.ACTIVE);
    }
}
