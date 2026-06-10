package com.lunarbase.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "reservoirs")
public class Reservoir {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true, nullable = false)
    private String reservoirCode;

    @Enumerated(EnumType.STRING)
    private ResourceType resourceType;

    private String location;
    private BigDecimal totalCapacityLiters;
    private BigDecimal currentVolumeLiters;
    private BigDecimal fillPercentage;
    private BigDecimal criticalLevelLiters;

    @Enumerated(EnumType.STRING)
    private ReservoirStatus status;

    private LocalDateTime lastMaintenance;
    private Integer maintenanceIntervalDays;
    private String notes;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public Reservoir() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getReservoirCode() {
        return reservoirCode;
    }

    public void setReservoirCode(String reservoirCode) {
        this.reservoirCode = reservoirCode;
    }

    public ResourceType getResourceType() {
        return resourceType;
    }

    public void setResourceType(ResourceType resourceType) {
        this.resourceType = resourceType;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public BigDecimal getTotalCapacityLiters() {
        return totalCapacityLiters;
    }

    public void setTotalCapacityLiters(BigDecimal totalCapacityLiters) {
        this.totalCapacityLiters = totalCapacityLiters;
    }

    public BigDecimal getCurrentVolumeLiters() {
        return currentVolumeLiters;
    }

    public void setCurrentVolumeLiters(BigDecimal currentVolumeLiters) {
        this.currentVolumeLiters = currentVolumeLiters;
    }

    public BigDecimal getFillPercentage() {
        return fillPercentage;
    }

    public void setFillPercentage(BigDecimal fillPercentage) {
        this.fillPercentage = fillPercentage;
    }

    public BigDecimal getCriticalLevelLiters() {
        return criticalLevelLiters;
    }

    public void setCriticalLevelLiters(BigDecimal criticalLevelLiters) {
        this.criticalLevelLiters = criticalLevelLiters;
    }

    public ReservoirStatus getStatus() {
        return status;
    }

    public void setStatus(ReservoirStatus status) {
        this.status = status;
    }

    public LocalDateTime getLastMaintenance() {
        return lastMaintenance;
    }

    public void setLastMaintenance(LocalDateTime lastMaintenance) {
        this.lastMaintenance = lastMaintenance;
    }

    public Integer getMaintenanceIntervalDays() {
        return maintenanceIntervalDays;
    }

    public void setMaintenanceIntervalDays(Integer maintenanceIntervalDays) {
        this.maintenanceIntervalDays = maintenanceIntervalDays;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
