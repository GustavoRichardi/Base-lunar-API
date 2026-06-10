package com.lunarbase.controller;

import com.lunarbase.model.Sensor;
import com.lunarbase.model.SensorStatus;
import com.lunarbase.service.SensorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/sensors")
@CrossOrigin(origins = "*", maxAge = 3600)
public class SensorController {

    private final SensorService sensorService;

    public SensorController(SensorService sensorService) {
        this.sensorService = sensorService;
    }

    @PostMapping
    public ResponseEntity<Sensor> create(@RequestBody Sensor sensor) {
        return ResponseEntity.status(HttpStatus.CREATED).body(sensorService.createSensor(sensor));
    }

    @GetMapping
    public ResponseEntity<List<Sensor>> getAll() {
        return ResponseEntity.ok(sensorService.getAllSensors());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sensor> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(sensorService.getSensorById(id));
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<Sensor> getByCode(@PathVariable String code) {
        return ResponseEntity.ok(sensorService.getSensorByCode(code));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sensor> update(@PathVariable UUID id, @RequestBody Sensor sensor) {
        return ResponseEntity.ok(sensorService.updateSensor(id, sensor));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        sensorService.deleteSensor(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/offline")
    public ResponseEntity<List<Sensor>> offline(@RequestParam(defaultValue = "10") int minutes) {
        return ResponseEntity.ok(sensorService.findOfflineSensors(minutes));
    }

    @GetMapping("/battery/low")
    public ResponseEntity<List<Sensor>> lowBattery(@RequestParam(defaultValue = "15") BigDecimal threshold) {
        return ResponseEntity.ok(sensorService.findSensorsWithLowBattery(threshold));
    }

    @GetMapping("/anomalies")
    public ResponseEntity<List<Sensor>> anomalies(@RequestParam String type,
                                                  @RequestParam BigDecimal maxThreshold) {
        return ResponseEntity.ok(sensorService.findSensorsWithAnomalies(type, maxThreshold));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Sensor>> byStatus(@PathVariable SensorStatus status) {
        return ResponseEntity.ok(sensorService.getSensorsByStatus(status));
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<List<Sensor>> byLocation(@PathVariable String location) {
        return ResponseEntity.ok(sensorService.getSensorsByLocation(location));
    }

    @GetMapping("/location/{location}/count")
    public ResponseEntity<Map<String, Object>> countByLocation(@PathVariable String location) {
        long count = sensorService.countActiveSensorsInLocation(location);
        return ResponseEntity.ok(Map.of("location", location, "activeSensors", count));
    }
}
