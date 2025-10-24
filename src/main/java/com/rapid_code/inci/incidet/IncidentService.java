package com.rapid_code.inci.incidet;

import java.util.List;

public interface IncidentService {
    IncidentResponse createIncident(IncidentRequest request, String reporterId);
    IncidentResponse updateIncident(String id, IncidentRequest request);
    void deleteIncident(String id);
    IncidentResponse getIncidentById(String id);
    List<IncidentResponse> getAllIncidentsFiltered(String type, String severity, String status);
    IncidentResponse updateIncidentStatus(String id, String status);
}
