package com.lunarbase.service;

import com.lunarbase.exception.ResourceNotFoundException;
import com.lunarbase.model.AlertStatus;
import com.lunarbase.model.OperationalAlert;
import com.lunarbase.repository.OperationalAlertRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class OperationalAlertService {

    private final OperationalAlertRepository alertRepository;

    public OperationalAlertService(OperationalAlertRepository alertRepository) {
        this.alertRepository = alertRepository;
    }

    @Transactional
    public OperationalAlert createAlert(OperationalAlert alert) {
        if (alert.getStatus() == null) {
            alert.setStatus(AlertStatus.ACTIVE);
        }
        return alertRepository.save(alert);
    }

    public List<OperationalAlert> getAllAlerts() {
        return alertRepository.findAll();
    }

    public OperationalAlert getAlertById(UUID id) {
        return alertRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Alerta", id.toString()));
    }

    public OperationalAlert getAlertByCode(String code) {
        return alertRepository.findByAlertCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Alerta", code));
    }

    @Transactional
    public OperationalAlert updateAlert(UUID id, OperationalAlert data) {
        OperationalAlert alert = getAlertById(id);
        alert.setAlertCode(data.getAlertCode());
        alert.setSeverity(data.getSeverity());
        alert.setAlertType(data.getAlertType());
        alert.setDescription(data.getDescription());
        alert.setAffectedZone(data.getAffectedZone());
        alert.setAffectedSystem(data.getAffectedSystem());
        alert.setStatus(data.getStatus());
        alert.setActionPriority(data.getActionPriority());
        return alertRepository.save(alert);
    }

    @Transactional
    public void deleteAlert(UUID id) {
        OperationalAlert alert = getAlertById(id);
        alertRepository.delete(alert);
    }

    public List<OperationalAlert> findAllOpenAlerts() {
        return alertRepository.findAllOpenAlerts();
    }

    public List<OperationalAlert> findCriticalOpenAlerts() {
        return alertRepository.findCriticalOpenAlerts();
    }

    public List<OperationalAlert> findUnacknowledgedAlerts() {
        return alertRepository.findUnacknowledgedAlerts();
    }

    @Transactional
    public OperationalAlert acknowledgeAlert(UUID id, String operatorName) {
        OperationalAlert alert = getAlertById(id);
        alert.setStatus(AlertStatus.ACKNOWLEDGED);
        alert.setAcknowledgedAt(LocalDateTime.now());
        alert.setAcknowledgedBy(operatorName);
        return alertRepository.save(alert);
    }

    @Transactional
    public OperationalAlert startResolution(UUID id) {
        OperationalAlert alert = getAlertById(id);
        alert.setStatus(AlertStatus.IN_PROGRESS);
        return alertRepository.save(alert);
    }

    @Transactional
    public OperationalAlert resolveAlert(UUID id, String resolutionAction, String resolvedBy) {
        OperationalAlert alert = getAlertById(id);
        alert.setStatus(AlertStatus.RESOLVED);
        alert.setResolutionAction(resolutionAction);
        alert.setResolvedBy(resolvedBy);
        alert.setResolvedAt(LocalDateTime.now());
        alert.setDurationMinutes(calculateDuration(alert));
        return alertRepository.save(alert);
    }

    public List<OperationalAlert> findSystemFailurePattern(String system, int days) {
        LocalDateTime since = LocalDateTime.now().minusDays(days);
        return alertRepository.findAlertsForSystemSince(system, since);
    }

    private Long calculateDuration(OperationalAlert alert) {
        if (alert.getCreatedAt() != null && alert.getResolvedAt() != null) {
            return ChronoUnit.MINUTES.between(alert.getCreatedAt(), alert.getResolvedAt());
        }
        return null;
    }
}
