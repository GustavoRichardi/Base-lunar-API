package com.lunarbase.service;

import com.lunarbase.exception.ResourceNotFoundException;
import com.lunarbase.model.Climatization;
import com.lunarbase.repository.ClimatizationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class ClimatizationService {

    private final ClimatizationRepository climatizationRepository;

    public ClimatizationService(ClimatizationRepository climatizationRepository) {
        this.climatizationRepository = climatizationRepository;
    }

    @Transactional
    public Climatization createZone(Climatization zone) {
        return climatizationRepository.save(zone);
    }

    public List<Climatization> getAllZones() {
        return climatizationRepository.findAll();
    }

    public Climatization getZoneById(UUID id) {
        return climatizationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Zona de climatizacao", id.toString()));
    }

    public Climatization getZoneByCode(String code) {
        return climatizationRepository.findByZoneCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Zona de climatizacao", code));
    }

    @Transactional
    public Climatization updateZone(UUID id, Climatization data) {
        Climatization zone = getZoneById(id);
        zone.setZoneCode(data.getZoneCode());
        zone.setZoneName(data.getZoneName());
        zone.setTargetTemperatureCelsius(data.getTargetTemperatureCelsius());
        zone.setCurrentTemperatureCelsius(data.getCurrentTemperatureCelsius());
        zone.setTargetHumidityPercentage(data.getTargetHumidityPercentage());
        zone.setCurrentHumidityPercentage(data.getCurrentHumidityPercentage());
        zone.setCo2LevelPpm(data.getCo2LevelPpm());
        zone.setOxygenLevelPercentage(data.getOxygenLevelPercentage());
        zone.setStatus(data.getStatus());
        zone.setHvacMode(data.getHvacMode());
        zone.setHeatingPowerKw(data.getHeatingPowerKw());
        zone.setCoolingPowerKw(data.getCoolingPowerKw());
        zone.setLastFilterChange(data.getLastFilterChange());
        zone.setFilterReplacementDueDays(data.getFilterReplacementDueDays());
        return climatizationRepository.save(zone);
    }

    @Transactional
    public void deleteZone(UUID id) {
        Climatization zone = getZoneById(id);
        climatizationRepository.delete(zone);
    }

    public List<Climatization> findZonesWithTemperatureDeviation(BigDecimal deviation) {
        return climatizationRepository.findZonesWithTemperatureDeviation(deviation);
    }

    public List<Climatization> findZonesWithHighCO2(BigDecimal threshold) {
        return climatizationRepository.findZonesWithHighCO2(threshold);
    }

    public List<Climatization> findZonesWithExcessiveHumidity(BigDecimal threshold) {
        return climatizationRepository.findZonesWithExcessiveHumidity(threshold);
    }

    public List<Climatization> findZonesDueForFilterReplacement(int daysThreshold) {
        return climatizationRepository.findZonesDueForFilterReplacement(daysThreshold);
    }

    @Transactional
    public Climatization recordFilterReplacement(UUID id) {
        Climatization zone = getZoneById(id);
        zone.setLastFilterChange(LocalDateTime.now());
        return climatizationRepository.save(zone);
    }

    public List<Climatization> findZonesInEmergencyMode() {
        return climatizationRepository.findAllZonesInEmergencyMode();
    }
}
