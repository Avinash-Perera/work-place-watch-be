package com.rapid_code.inci.incidet;

import com.rapid_code.inci.user.User;
import org.springframework.stereotype.Component;

@Component
public class IncidentFactory {

    public Incident createIncident(IncidentRequest request, User reporter) {
        return Incident.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .type(request.getType())
                .severity(request.getSeverity())
                .status("OPEN")
                .location(request.getLocation())
                .reportedBy(reporter)
                .build();
    }
}