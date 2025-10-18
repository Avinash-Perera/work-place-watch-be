package com.rapid_code.inci.incidet;


import com.rapid_code.inci.user.User;
import com.rapid_code.inci.user.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class IncidentServiceImpl implements IncidentService {

    private final IncidentRepository incidentRepository;
    private final UserRepository userRepository;
    private final IncidentMapper mapper;
    private final IncidentFactory factory;

    @Override
    public IncidentResponse createIncident(IncidentRequest request, String reporterId) {
        User reporter = userRepository.findById(reporterId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Incident incident = factory.createIncident(request, reporter);
        return mapper.toResponse(incidentRepository.save(incident));
    }

    @Override
    public IncidentResponse updateIncident(String id, IncidentRequest request) {
        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Incident not found"));
        incident.setTitle(request.getTitle());
        incident.setDescription(request.getDescription());
        incident.setType(request.getType());
        incident.setSeverity(request.getSeverity());
        incident.setLocation(request.getLocation());
        return mapper.toResponse(incidentRepository.save(incident));
    }

    @Override
    public void deleteIncident(String id) {
        incidentRepository.deleteById(id);
    }

    @Override
    public IncidentResponse getIncidentById(String id) {
        // TODO: Add security

        /**
         *  IF Role Employee
         *  Can only get his incident
         *
         *  Else can get any incident
         *
         * */
        return incidentRepository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new RuntimeException("Incident not found"));
    }


    @Override
    public List<IncidentResponse> getAllIncidents() {
        /**
         *  IF Role Employee
         *  Can only get his incidents
         *
         *  Else can view all incident
         *
         * */
        return incidentRepository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public List<IncidentResponse> getAllIncidentsFiltered(String type, String severity, String status) {
        List<Incident> all = incidentRepository.findAll();

        String t = (type != null && !type.isBlank()) ? type.trim() : null;
        String s = (severity != null && !severity.isBlank()) ? severity.trim() : null;
        String st = (status != null && !status.isBlank()) ? status.trim() : null;

        return all.stream()
                .filter(i -> t == null  || i.getType().equalsIgnoreCase(t))
                .filter(i -> s == null  || i.getSeverity().equalsIgnoreCase(s))
                .filter(i -> st == null || i.getStatus().equalsIgnoreCase(st))
                .map(mapper::toResponse)
                .toList();
    }
}