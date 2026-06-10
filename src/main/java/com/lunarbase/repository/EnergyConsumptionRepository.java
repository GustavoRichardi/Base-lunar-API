package com.lunarbase.repository;

import com.lunarbase.model.EnergyConsumption;
import com.lunarbase.model.EnergyPriority;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface EnergyConsumptionRepository extends JpaRepository<EnergyConsumption, UUID> {

    List<EnergyConsumption> findBySystemName(String systemName);

    List<EnergyConsumption> findByPriority(EnergyPriority priority);

    @Query("SELECT AVG(e.powerConsumptionKw) FROM EnergyConsumption e " +
           "WHERE e.systemName = :systemName AND e.measurementTime BETWEEN :start AND :end")
    BigDecimal getAveragePowerConsumption(@Param("systemName") String systemName,
                                          @Param("start") LocalDateTime start,
                                          @Param("end") LocalDateTime end);

    @Query("SELECT SUM(e.energyConsumedKwh) FROM EnergyConsumption e " +
           "WHERE e.measurementTime BETWEEN :start AND :end")
    BigDecimal getTotalEnergyConsumedInPeriod(@Param("start") LocalDateTime start,
                                              @Param("end") LocalDateTime end);

    @Query("SELECT e FROM EnergyConsumption e " +
           "WHERE e.priority = com.lunarbase.model.EnergyPriority.CRITICAL " +
           "AND e.powerConsumptionKw > :threshold AND e.measurementTime > :since")
    List<EnergyConsumption> findCriticalSystemsOverThreshold(@Param("threshold") BigDecimal threshold,
                                                             @Param("since") LocalDateTime since);

    @Query("SELECT AVG(e.powerConsumptionKw) FROM EnergyConsumption e WHERE e.measurementTime > :since")
    BigDecimal getAveragePowerConsumptionSince(@Param("since") LocalDateTime since);
}
