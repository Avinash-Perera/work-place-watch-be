package com.rapid_code.inci.incidet;

import com.rapid_code.inci.user.User;
import com.rapid_code.inci.user.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AuditLogServiceImpl implements AuditLogService {

    private final AuditLogRepository auditLogRepository;
    private final IncidentRepository incidentRepository;
    private final UserRepository userRepository;

    @Override
    public List<AuditLogEntry> listLogs(String incidentId) {
        return incidentRepository.findById(incidentId)
                .orElseThrow(() -> new RuntimeException("Incident not found"))
                .getAuditLogs();
    }

    @Override
    public void addLog(String incidentId, String action, String details, String performerId) {
        Incident incident = incidentRepository.findById(incidentId)
                .orElseThrow(() -> new RuntimeException("Incident not found"));
        User performer = userRepository.findById(performerId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        AuditLogEntry entry = AuditLogEntry.builder()
                .incident(incident)
                .action(action)
                .details(details)
                .performedBy(performer)
                .timestamp(LocalDateTime.now())
                .build();
        auditLogRepository.save(entry);
    }
}
