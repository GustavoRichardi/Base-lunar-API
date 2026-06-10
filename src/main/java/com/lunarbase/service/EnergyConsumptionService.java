package com.lunarbase.service;

import com.lunarbase.exception.ResourceNotFoundException;
import com.lunarbase.model.EnergyConsumption;
import com.lunarbase.model.EnergyPriority;
import com.lunarbase.repository.EnergyConsumptionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class EnergyConsumptionService {

    private final EnergyConsumptionRepository energyRepository;

    public EnergyConsumptionService(EnergyConsumptionRepository energyRepository) {
        this.energyRepository = energyRepository;
    }

    @Transactional
    public EnergyConsumption createRecord(EnergyConsumption record) {
        return energyRepository.save(record);
    }

    public List<EnergyConsumption> getAllRecords() {
        return energyRepository.findAll();
    }

    public EnergyConsumption getRecordById(UUID id) {
        return energyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Registro de energia", id.toString()));
    }

    @Transactional
    public EnergyConsumption updateRecord(UUID id, EnergyConsumption data) {
        EnergyConsumption record = getRecordById(id);
        record.setSystemName(data.getSystemName());
        record.setPowerConsumptionKw(data.getPowerConsumptionKw());
        record.setEnergyConsumedKwh(data.getEnergyConsumedKwh());
        record.setEfficiencyPercentage(data.getEfficiencyPercentage());
        record.setMeasurementTime(data.getMeasurementTime());
        record.setDurationMinutes(data.getDurationMinutes());
        record.setPriority(data.getPriority());
        record.setSolarPanelOutputKw(data.getSolarPanelOutputKw());
        record.setBatteryLevelPercentage(data.getBatteryLevelPercentage());
        record.setNotes(data.getNotes());
        return energyRepository.save(record);
    }

    @Transactional
    public void deleteRecord(UUID id) {
        EnergyConsumption record = getRecordById(id);
        energyRepository.delete(record);
    }

    public List<EnergyConsumption> getBySystemName(String systemName) {
        return energyRepository.findBySystemName(systemName);
    }

    public List<EnergyConsumption> getByPriority(EnergyPriority priority) {
        return energyRepository.findByPriority(priority);
    }

    public BigDecimal getAverageConsumption(String systemName, LocalDateTime start, LocalDateTime end) {
        BigDecimal avg = energyRepository.getAveragePowerConsumption(systemName, start, end);
        return avg != null ? avg : BigDecimal.ZERO;
    }

    public BigDecimal getTotalConsumptionInPeriod(LocalDateTime start, LocalDateTime end) {
        BigDecimal total = energyRepository.getTotalEnergyConsumedInPeriod(start, end);
        return total != null ? total : BigDecimal.ZERO;
    }

    public List<EnergyConsumption> findCriticalConsumption(BigDecimal threshold) {
        LocalDateTime lastHour = LocalDateTime.now().minusHours(1);
        return energyRepository.findCriticalSystemsOverThreshold(threshold, lastHour);
    }

    public BigDecimal estimateBatteryAutonomy(BigDecimal totalBatteryKwh, BigDecimal currentBatteryPercent,
                                              int lookbackHours) {
        LocalDateTime since = LocalDateTime.now().minusHours(lookbackHours);
        BigDecimal avgConsumption = energyRepository.getAveragePowerConsumptionSince(since);

        if (avgConsumption == null || avgConsumption.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.valueOf(-1);
        }

        BigDecimal availableKwh = totalBatteryKwh
                .multiply(currentBatteryPercent)
                .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);

        return availableKwh.divide(avgConsumption, 2, RoundingMode.HALF_UP);
    }
}
