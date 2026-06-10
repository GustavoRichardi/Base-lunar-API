package com.lunarbase.controller;

import com.lunarbase.model.Reservoir;
import com.lunarbase.model.ReservoirStatus;
import com.lunarbase.model.ResourceType;
import com.lunarbase.service.ReservoirService;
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
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/reservoirs")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ReservoirController {

    private final ReservoirService reservoirService;

    public ReservoirController(ReservoirService reservoirService) {
        this.reservoirService = reservoirService;
    }

    @PostMapping
    public ResponseEntity<Reservoir> create(@RequestBody Reservoir reservoir) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservoirService.createReservoir(reservoir));
    }

    @GetMapping
    public ResponseEntity<List<Reservoir>> getAll() {
        return ResponseEntity.ok(reservoirService.getAllReservoirs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservoir> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(reservoirService.getReservoirById(id));
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<Reservoir> getByCode(@PathVariable String code) {
        return ResponseEntity.ok(reservoirService.getReservoirByCode(code));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reservoir> update(@PathVariable UUID id, @RequestBody Reservoir reservoir) {
        return ResponseEntity.ok(reservoirService.updateReservoir(id, reservoir));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        reservoirService.deleteReservoir(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/critical-level")
    public ResponseEntity<List<Reservoir>> criticalLevel() {
        return ResponseEntity.ok(reservoirService.findReservoirsAtCriticalLevel());
    }

    @GetMapping("/maintenance-due")
    public ResponseEntity<List<Reservoir>> maintenanceDue() {
        return ResponseEntity.ok(reservoirService.findReservoirsDueForMaintenance());
    }

    @PutMapping("/{id}/maintenance")
    public ResponseEntity<Reservoir> recordMaintenance(@PathVariable UUID id) {
        return ResponseEntity.ok(reservoirService.recordMaintenance(id));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<Reservoir>> byType(@PathVariable ResourceType type) {
        return ResponseEntity.ok(
                reservoirService.getAllReservoirs().stream()
                        .filter(r -> r.getResourceType() == type)
                        .toList());
    }

    @GetMapping("/type/{type}/total")
    public ResponseEntity<Map<String, Object>> totalByType(@PathVariable ResourceType type) {
        BigDecimal total = reservoirService.getTotalVolumeByType(type);
        return ResponseEntity.ok(Map.of("resourceType", type, "totalVolumeLiters", total));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Reservoir>> byStatus(@PathVariable ReservoirStatus status) {
        return ResponseEntity.ok(
                reservoirService.getAllReservoirs().stream()
                        .filter(r -> r.getStatus() == status)
                        .toList());
    }
}
