package com.lunarbase.repository;

import com.lunarbase.model.Reservoir;
import com.lunarbase.model.ReservoirStatus;
import com.lunarbase.model.ResourceType;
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
public interface ReservoirRepository extends JpaRepository<Reservoir, UUID> {

    Optional<Reservoir> findByReservoirCode(String reservoirCode);

    List<Reservoir> findByResourceType(ResourceType resourceType);

    List<Reservoir> findByStatus(ReservoirStatus status);

    @Query("SELECT r FROM Reservoir r WHERE r.fillPercentage < 20 OR r.currentVolumeLiters < r.criticalLevelLiters")
    List<Reservoir> findReservoirsAtCriticalLevel();

    @Query("SELECT r FROM Reservoir r WHERE r.lastMaintenance < :threshold")
    List<Reservoir> findReservoirsDueForMaintenance(@Param("threshold") LocalDateTime threshold);

    @Query("SELECT SUM(r.currentVolumeLiters) FROM Reservoir r WHERE r.resourceType = :type")
    BigDecimal getTotalStoredVolumeByType(@Param("type") ResourceType type);
}
