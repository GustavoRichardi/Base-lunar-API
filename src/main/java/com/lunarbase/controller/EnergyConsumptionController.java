package com.lunarbase.controller;

import com.lunarbase.model.EnergyConsumption;
import com.lunarbase.model.EnergyPriority;
import com.lunarbase.service.EnergyConsumptionService;
import org.springframework.format.annotation.DateTimeFormat;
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
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/energy")
@CrossOrigin(origins = "*", maxAge = 3600)
public class EnergyConsumptionController {

    private final EnergyConsumptionService energyService;

    public EnergyConsumptionController(EnergyConsumptionService energyService) {
        this.energyService = energyService;
    }

    @PostMapping
    public ResponseEntity<EnergyConsumption> create(@RequestBody EnergyConsumption record) {
        return ResponseEntity.status(HttpStatus.CREATED).body(energyService.createRecord(record));
    }

    @GetMapping
    public ResponseEntity<List<EnergyConsumption>> getAll() {
        return ResponseEntity.ok(energyService.getAllRecords());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnergyConsumption> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(energyService.getRecordById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EnergyConsumption> update(@PathVariable UUID id,
                                                    @RequestBody EnergyConsumption record) {
        return ResponseEntity.ok(energyService.updateRecord(id, record));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        energyService.deleteRecord(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/critical")
    public ResponseEntity<List<EnergyConsumption>> critical(
            @RequestParam(defaultValue = "5.0") BigDecimal threshold) {
        return ResponseEntity.ok(energyService.findCriticalConsumption(threshold));
    }

    @GetMapping("/analysis/average")
    public ResponseEntity<Map<String, Object>> average(
            @RequestParam String system,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime) {
        BigDecimal avg = energyService.getAverageConsumption(system, startTime, endTime);
        return ResponseEntity.ok(Map.of("system", system, "averagePowerKw", avg));
    }

    @GetMapping("/analysis/total")
    public ResponseEntity<Map<String, Object>> total(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime) {
        BigDecimal total = energyService.getTotalConsumptionInPeriod(startTime, endTime);
        return ResponseEntity.ok(Map.of("totalEnergyKwh", total));
    }

    @GetMapping("/forecast/autonomy")
    public ResponseEntity<Map<String, Object>> autonomy(
            @RequestParam BigDecimal totalBatteryKwh,
            @RequestParam BigDecimal currentBatteryPercent,
            @RequestParam(defaultValue = "6") int lookbackHours) {
        BigDecimal hours = energyService.estimateBatteryAutonomy(
                totalBatteryKwh, currentBatteryPercent, lookbackHours);
        return ResponseEntity.ok(Map.of("estimatedAutonomyHours", hours));
    }

    @GetMapping("/system/{systemName}")
    public ResponseEntity<List<EnergyConsumption>> bySystem(@PathVariable String systemName) {
        return ResponseEntity.ok(energyService.getBySystemName(systemName));
    }

    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<EnergyConsumption>> byPriority(@PathVariable EnergyPriority priority) {
        return ResponseEntity.ok(energyService.getByPriority(priority));
    }
}
