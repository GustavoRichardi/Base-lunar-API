package com.lunarbase.controller;

import com.lunarbase.model.AlertSeverity;
import com.lunarbase.model.OperationalAlert;
import com.lunarbase.service.OperationalAlertService;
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

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/alerts")
@CrossOrigin(origins = "*", maxAge = 3600)
public class OperationalAlertController {

    private final OperationalAlertService alertService;

    public OperationalAlertController(OperationalAlertService alertService) {
        this.alertService = alertService;
    }

    @PostMapping
    public ResponseEntity<OperationalAlert> create(@RequestBody OperationalAlert alert) {
        return ResponseEntity.status(HttpStatus.CREATED).body(alertService.createAlert(alert));
    }

    @GetMapping
    public ResponseEntity<List<OperationalAlert>> getAll() {
        return ResponseEntity.ok(alertService.getAllAlerts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OperationalAlert> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(alertService.getAlertById(id));
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<OperationalAlert> getByCode(@PathVariable String code) {
        return ResponseEntity.ok(alertService.getAlertByCode(code));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OperationalAlert> update(@PathVariable UUID id,
                                                   @RequestBody OperationalAlert alert) {
        return ResponseEntity.ok(alertService.updateAlert(id, alert));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        alertService.deleteAlert(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/open")
    public ResponseEntity<List<OperationalAlert>> open() {
        return ResponseEntity.ok(alertService.findAllOpenAlerts());
    }

    @GetMapping("/critical")
    public ResponseEntity<List<OperationalAlert>> critical() {
        return ResponseEntity.ok(alertService.findCriticalOpenAlerts());
    }

    @GetMapping("/unacknowledged")
    public ResponseEntity<List<OperationalAlert>> unacknowledged() {
        return ResponseEntity.ok(alertService.findUnacknowledgedAlerts());
    }

    @PutMapping("/{id}/acknowledge")
    public ResponseEntity<OperationalAlert> acknowledge(@PathVariable UUID id,
                                                        @RequestParam String operatorName) {
        return ResponseEntity.ok(alertService.acknowledgeAlert(id, operatorName));
    }

    @PutMapping("/{id}/start")
    public ResponseEntity<OperationalAlert> startResolution(@PathVariable UUID id) {
        return ResponseEntity.ok(alertService.startResolution(id));
    }

    @PutMapping("/{id}/resolve")
    public ResponseEntity<OperationalAlert> resolve(@PathVariable UUID id,
                                                    @RequestParam String resolutionAction,
                                                    @RequestParam String resolvedBy) {
        return ResponseEntity.ok(alertService.resolveAlert(id, resolutionAction, resolvedBy));
    }

    @GetMapping("/system/{systemName}")
    public ResponseEntity<List<OperationalAlert>> bySystem(@PathVariable String systemName,
                                                           @RequestParam(defaultValue = "7") int days) {
        return ResponseEntity.ok(alertService.findSystemFailurePattern(systemName, days));
    }

    @GetMapping("/severity/{severity}")
    public ResponseEntity<List<OperationalAlert>> bySeverity(@PathVariable AlertSeverity severity) {
        return ResponseEntity.ok(
                alertService.getAllAlerts().stream()
                        .filter(a -> a.getSeverity() == severity)
                        .toList());
    }
}
