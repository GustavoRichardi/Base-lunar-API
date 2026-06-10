package com.lunarbase.repository;

import com.lunarbase.model.OperationalAlert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OperationalAlertRepository extends JpaRepository<OperationalAlert, UUID> {

    Optional<OperationalAlert> findByAlertCode(String alertCode);

    @Query("SELECT a FROM OperationalAlert a WHERE a.status IN (" +
           "com.lunarbase.model.AlertStatus.ACTIVE, " +
           "com.lunarbase.model.AlertStatus.ACKNOWLEDGED, " +
           "com.lunarbase.model.AlertStatus.IN_PROGRESS)")
    List<OperationalAlert> findAllOpenAlerts();

    @Query("SELECT a FROM OperationalAlert a WHERE a.severity IN (" +
           "com.lunarbase.model.AlertSeverity.CRITICAL, com.lunarbase.model.AlertSeverity.HIGH) " +
           "AND a.status <> com.lunarbase.model.AlertStatus.RESOLVED " +
           "AND a.status <> com.lunarbase.model.AlertStatus.CANCELLED")
    List<OperationalAlert> findCriticalOpenAlerts();

    @Query("SELECT a FROM OperationalAlert a WHERE a.affectedSystem = :system AND a.createdAt > :since")
    List<OperationalAlert> findAlertsForSystemSince(@Param("system") String system,
                                                    @Param("since") LocalDateTime since);

    @Query("SELECT a FROM OperationalAlert a WHERE a.alertType = :type " +
           "AND a.status = com.lunarbase.model.AlertStatus.RESOLVED AND a.resolvedAt > :since")
    List<OperationalAlert> findResolvedAlertsByTypeSince(@Param("type") String type,
                                                         @Param("since") LocalDateTime since);

    @Query("SELECT a FROM OperationalAlert a WHERE a.acknowledgedAt IS NULL " +
           "AND a.status = com.lunarbase.model.AlertStatus.ACTIVE")
    List<OperationalAlert> findUnacknowledgedAlerts();
}
