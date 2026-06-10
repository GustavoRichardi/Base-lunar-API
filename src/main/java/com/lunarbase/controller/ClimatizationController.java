package com.lunarbase.controller;

import com.lunarbase.model.Climatization;
import com.lunarbase.model.ClimatizationStatus;
import com.lunarbase.service.ClimatizationService;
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
import java.util.UUID;

@RestController
@RequestMapping("/climate")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ClimatizationController {

    private final ClimatizationService climatizationService;

    public ClimatizationController(ClimatizationService climatizationService) {
        this.climatizationService = climatizationService;
    }

    @PostMapping
    public ResponseEntity<Climatization> create(@RequestBody Climatization zone) {
        return ResponseEntity.status(HttpStatus.CREATED).body(climatizationService.createZone(zone));
    }

    @GetMapping
    public ResponseEntity<List<Climatization>> getAll() {
        return ResponseEntity.ok(climatizationService.getAllZones());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Climatization> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(climatizationService.getZoneById(id));
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<Climatization> getByCode(@PathVariable String code) {
        return ResponseEntity.ok(climatizationService.getZoneByCode(code));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Climatization> update(@PathVariable UUID id, @RequestBody Climatization zone) {
        return ResponseEntity.ok(climatizationService.updateZone(id, zone));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        climatizationService.deleteZone(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/alerts/temperature")
    public ResponseEntity<List<Climatization>> temperatureAlerts(
            @RequestParam(defaultValue = "2.0") BigDecimal deviation) {
        return ResponseEntity.ok(climatizationService.findZonesWithTemperatureDeviation(deviation));
    }

    @GetMapping("/alerts/co2")
    public ResponseEntity<List<Climatization>> co2Alerts(
            @RequestParam(defaultValue = "1000") BigDecimal threshold) {
        return ResponseEntity.ok(climatizationService.findZonesWithHighCO2(threshold));
    }

    @GetMapping("/alerts/humidity")
    public ResponseEntity<List<Climatization>> humidityAlerts(
            @RequestParam(defaultValue = "80") BigDecimal threshold) {
        return ResponseEntity.ok(climatizationService.findZonesWithExcessiveHumidity(threshold));
    }

    @GetMapping("/alerts/emergency")
    public ResponseEntity<List<Climatization>> emergency() {
        return ResponseEntity.ok(climatizationService.findZonesInEmergencyMode());
    }

    @GetMapping("/maintenance")
    public ResponseEntity<List<Climatization>> maintenance(
            @RequestParam(defaultValue = "7") int days) {
        return ResponseEntity.ok(climatizationService.findZonesDueForFilterReplacement(days));
    }

    @PutMapping("/{id}/filter")
    public ResponseEntity<Climatization> replaceFilter(@PathVariable UUID id) {
        return ResponseEntity.ok(climatizationService.recordFilterReplacement(id));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Climatization>> byStatus(@PathVariable ClimatizationStatus status) {
        return ResponseEntity.ok(
                climatizationService.getAllZones().stream()
                        .filter(z -> z.getStatus() == status)
                        .toList());
    }
}
