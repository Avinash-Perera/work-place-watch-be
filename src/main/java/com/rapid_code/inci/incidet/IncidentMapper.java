package com.rapid_code.inci.incidet;
import org.springframework.stereotype.Component;

@Component
public class IncidentMapper {

    public IncidentResponse toResponse(Incident incident) {
        return IncidentResponse.builder()
                .id(incident.getId())
                .title(incident.getTitle())
                .description(incident.getDescription())
                .type(incident.getType())
                .severity(incident.getSeverity())
                .status(incident.getStatus())
                .location(incident.getLocation())
                .reportedBy(incident.getReportedBy() != null ? incident.getReportedBy().getFullName() : null)
                .createdAt(incident.getCreatedAt())
                .updatedAt(incident.getUpdatedAt())
                .build();
    }
}
