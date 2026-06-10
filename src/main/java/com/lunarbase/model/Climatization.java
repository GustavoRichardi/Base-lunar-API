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
@Table(name = "climatization")
public class Climatization {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true, nullable = false)
    private String zoneCode;

    private String zoneName;
    private BigDecimal targetTemperatureCelsius;
    private BigDecimal currentTemperatureCelsius;
    private BigDecimal targetHumidityPercentage;
    private BigDecimal currentHumidityPercentage;
    private BigDecimal co2LevelPpm;
    private BigDecimal oxygenLevelPercentage;

    @Enumerated(EnumType.STRING)
    private ClimatizationStatus status;

    @Enumerated(EnumType.STRING)
    private HVACMode hvacMode;

    private BigDecimal heatingPowerKw;
    private BigDecimal coolingPowerKw;
    private LocalDateTime lastFilterChange;
    private Integer filterReplacementDueDays;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public Climatization() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getZoneCode() {
        return zoneCode;
    }

    public void setZoneCode(String zoneCode) {
        this.zoneCode = zoneCode;
    }

    public String getZoneName() {
        return zoneName;
    }

    public void setZoneName(String zoneName) {
        this.zoneName = zoneName;
    }

    public BigDecimal getTargetTemperatureCelsius() {
        return targetTemperatureCelsius;
    }

    public void setTargetTemperatureCelsius(BigDecimal targetTemperatureCelsius) {
        this.targetTemperatureCelsius = targetTemperatureCelsius;
    }

    public BigDecimal getCurrentTemperatureCelsius() {
        return currentTemperatureCelsius;
    }

    public void setCurrentTemperatureCelsius(BigDecimal currentTemperatureCelsius) {
        this.currentTemperatureCelsius = currentTemperatureCelsius;
    }

    public BigDecimal getTargetHumidityPercentage() {
        return targetHumidityPercentage;
    }

    public void setTargetHumidityPercentage(BigDecimal targetHumidityPercentage) {
        this.targetHumidityPercentage = targetHumidityPercentage;
    }

    public BigDecimal getCurrentHumidityPercentage() {
        return currentHumidityPercentage;
    }

    public void setCurrentHumidityPercentage(BigDecimal currentHumidityPercentage) {
        this.currentHumidityPercentage = currentHumidityPercentage;
    }

    public BigDecimal getCo2LevelPpm() {
        return co2LevelPpm;
    }

    public void setCo2LevelPpm(BigDecimal co2LevelPpm) {
        this.co2LevelPpm = co2LevelPpm;
    }

    public BigDecimal getOxygenLevelPercentage() {
        return oxygenLevelPercentage;
    }

    public void setOxygenLevelPercentage(BigDecimal oxygenLevelPercentage) {
        this.oxygenLevelPercentage = oxygenLevelPercentage;
    }

    public ClimatizationStatus getStatus() {
        return status;
    }

    public void setStatus(ClimatizationStatus status) {
        this.status = status;
    }

    public HVACMode getHvacMode() {
        return hvacMode;
    }

    public void setHvacMode(HVACMode hvacMode) {
        this.hvacMode = hvacMode;
    }

    public BigDecimal getHeatingPowerKw() {
        return heatingPowerKw;
    }

    public void setHeatingPowerKw(BigDecimal heatingPowerKw) {
        this.heatingPowerKw = heatingPowerKw;
    }

    public BigDecimal getCoolingPowerKw() {
        return coolingPowerKw;
    }

    public void setCoolingPowerKw(BigDecimal coolingPowerKw) {
        this.coolingPowerKw = coolingPowerKw;
    }

    public LocalDateTime getLastFilterChange() {
        return lastFilterChange;
    }

    public void setLastFilterChange(LocalDateTime lastFilterChange) {
        this.lastFilterChange = lastFilterChange;
    }

    public Integer getFilterReplacementDueDays() {
        return filterReplacementDueDays;
    }

    public void setFilterReplacementDueDays(Integer filterReplacementDueDays) {
        this.filterReplacementDueDays = filterReplacementDueDays;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
