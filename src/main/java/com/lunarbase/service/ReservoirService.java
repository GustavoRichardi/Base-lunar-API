package com.lunarbase.service;

import com.lunarbase.exception.ResourceNotFoundException;
import com.lunarbase.model.Reservoir;
import com.lunarbase.model.ReservoirStatus;
import com.lunarbase.model.ResourceType;
import com.lunarbase.repository.ReservoirRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class ReservoirService {

    private final ReservoirRepository reservoirRepository;

    public ReservoirService(ReservoirRepository reservoirRepository) {
        this.reservoirRepository = reservoirRepository;
    }

    @Transactional
    public Reservoir createReservoir(Reservoir reservoir) {
        updateFillPercentage(reservoir);
        return reservoirRepository.save(reservoir);
    }

    public List<Reservoir> getAllReservoirs() {
        return reservoirRepository.findAll();
    }

    public Reservoir getReservoirById(UUID id) {
        return reservoirRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservatorio", id.toString()));
    }

    public Reservoir getReservoirByCode(String code) {
        return reservoirRepository.findByReservoirCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Reservatorio", code));
    }

    @Transactional
    public Reservoir updateReservoir(UUID id, Reservoir data) {
        Reservoir reservoir = getReservoirById(id);
        reservoir.setReservoirCode(data.getReservoirCode());
        reservoir.setResourceType(data.getResourceType());
        reservoir.setLocation(data.getLocation());
        reservoir.setTotalCapacityLiters(data.getTotalCapacityLiters());
        reservoir.setCurrentVolumeLiters(data.getCurrentVolumeLiters());
        reservoir.setCriticalLevelLiters(data.getCriticalLevelLiters());
        reservoir.setStatus(data.getStatus());
        reservoir.setLastMaintenance(data.getLastMaintenance());
        reservoir.setMaintenanceIntervalDays(data.getMaintenanceIntervalDays());
        reservoir.setNotes(data.getNotes());
        updateFillPercentage(reservoir);
        return reservoirRepository.save(reservoir);
    }

    @Transactional
    public void deleteReservoir(UUID id) {
        Reservoir reservoir = getReservoirById(id);
        reservoirRepository.delete(reservoir);
    }

    public List<Reservoir> findReservoirsAtCriticalLevel() {
        return reservoirRepository.findReservoirsAtCriticalLevel();
    }

    public List<Reservoir> findReservoirsDueForMaintenance() {
        return reservoirRepository.findReservoirsDueForMaintenance(LocalDateTime.now());
    }

    @Transactional
    public Reservoir recordMaintenance(UUID id) {
        Reservoir reservoir = getReservoirById(id);
        reservoir.setLastMaintenance(LocalDateTime.now());
        reservoir.setStatus(ReservoirStatus.OPERATIONAL);
        return reservoirRepository.save(reservoir);
    }

    public BigDecimal getTotalVolumeByType(ResourceType type) {
        BigDecimal total = reservoirRepository.getTotalStoredVolumeByType(type);
        return total != null ? total : BigDecimal.ZERO;
    }

    private void updateFillPercentage(Reservoir reservoir) {
        if (reservoir.getTotalCapacityLiters() != null
                && reservoir.getCurrentVolumeLiters() != null
                && reservoir.getTotalCapacityLiters().compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal percentage = reservoir.getCurrentVolumeLiters()
                    .multiply(BigDecimal.valueOf(100))
                    .divide(reservoir.getTotalCapacityLiters(), 2, RoundingMode.HALF_UP);
            reservoir.setFillPercentage(percentage);
        }
    }
}
