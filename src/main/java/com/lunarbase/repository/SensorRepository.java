package com.lunarbase.repository;

import com.lunarbase.model.Sensor;
import com.lunarbase.model.SensorStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface SensorRepository extends JpaRepository<Sensor, UUID> {

    Optional<Sensor> findBySensorCode(String sensorCode);

    List<Sensor> findByStatus(SensorStatus status);

    List<Sensor> findByLocationAndStatus(String location, SensorStatus status);

    @Query("SELECT s FROM Sensor s WHERE s.status = :status OR s.lastReadingTime < :threshold")
    List<Sensor> findOfflineSensorsNotReportingSince(@Param("status") SensorStatus status,
                                                     @Param("threshold") LocalDateTime threshold);

    @Query("SELECT s FROM Sensor s WHERE s.batteryLevel < :threshold")
    List<Sensor> findSensorsBelowBatteryThreshold(@Param("threshold") BigDecimal threshold);

    @Query("SELECT s FROM Sensor s WHERE s.sensorType = :type AND s.currentValue > :maxThreshold")
    List<Sensor> findSensorsExceedingThreshold(@Param("type") String type,
                                               @Param("maxThreshold") BigDecimal maxThreshold);

    long countByLocationAndStatus(String location, SensorStatus status);
}
