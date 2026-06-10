package com.lunarbase.repository;

import com.lunarbase.model.Climatization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ClimatizationRepository extends JpaRepository<Climatization, UUID> {

    Optional<Climatization> findByZoneCode(String zoneCode);

    @Query("SELECT c FROM Climatization c " +
           "WHERE ABS(c.currentTemperatureCelsius - c.targetTemperatureCelsius) > :deviation")
    List<Climatization> findZonesWithTemperatureDeviation(@Param("deviation") BigDecimal deviation);

    @Query("SELECT c FROM Climatization c WHERE c.co2LevelPpm > :threshold")
    List<Climatization> findZonesWithHighCO2(@Param("threshold") BigDecimal threshold);

    @Query("SELECT c FROM Climatization c WHERE c.currentHumidityPercentage > :threshold")
    List<Climatization> findZonesWithExcessiveHumidity(@Param("threshold") BigDecimal threshold);

    @Query("SELECT c FROM Climatization c WHERE c.filterReplacementDueDays <= :daysThreshold")
    List<Climatization> findZonesDueForFilterReplacement(@Param("daysThreshold") Integer daysThreshold);

    @Query("SELECT c FROM Climatization c WHERE c.status = com.lunarbase.model.ClimatizationStatus.EMERGENCY_MODE")
    List<Climatization> findAllZonesInEmergencyMode();
}
