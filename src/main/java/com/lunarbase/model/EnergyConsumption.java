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

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "energy_consumption")
public class EnergyConsumption {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String systemName;
    private BigDecimal powerConsumptionKw;
    private BigDecimal energyConsumedKwh;
    private BigDecimal efficiencyPercentage;
    private LocalDateTime measurementTime;
    private Integer durationMinutes;

    @Enumerated(EnumType.STRING)
    private EnergyPriority priority;

    private BigDecimal solarPanelOutputKw;
    private BigDecimal batteryLevelPercentage;
    private String notes;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    public EnergyConsumption() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getSystemName() {
        return systemName;
    }

    public void setSystemName(String systemName) {
        this.systemName = systemName;
    }

    public BigDecimal getPowerConsumptionKw() {
        return powerConsumptionKw;
    }

    public void setPowerConsumptionKw(BigDecimal powerConsumptionKw) {
        this.powerConsumptionKw = powerConsumptionKw;
    }

    public BigDecimal getEnergyConsumedKwh() {
        return energyConsumedKwh;
    }

    public void setEnergyConsumedKwh(BigDecimal energyConsumedKwh) {
        this.energyConsumedKwh = energyConsumedKwh;
    }

    public BigDecimal getEfficiencyPercentage() {
        return efficiencyPercentage;
    }

    public void setEfficiencyPercentage(BigDecimal efficiencyPercentage) {
        this.efficiencyPercentage = efficiencyPercentage;
    }

    public LocalDateTime getMeasurementTime() {
        return measurementTime;
    }

    public void setMeasurementTime(LocalDateTime measurementTime) {
        this.measurementTime = measurementTime;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public EnergyPriority getPriority() {
        return priority;
    }

    public void setPriority(EnergyPriority priority) {
        this.priority = priority;
    }

    public BigDecimal getSolarPanelOutputKw() {
        return solarPanelOutputKw;
    }

    public void setSolarPanelOutputKw(BigDecimal solarPanelOutputKw) {
        this.solarPanelOutputKw = solarPanelOutputKw;
    }

    public BigDecimal getBatteryLevelPercentage() {
        return batteryLevelPercentage;
    }

    public void setBatteryLevelPercentage(BigDecimal batteryLevelPercentage) {
        this.batteryLevelPercentage = batteryLevelPercentage;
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
}
