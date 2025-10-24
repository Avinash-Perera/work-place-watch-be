package com.rapid_code.inci.incidet;


import com.rapid_code.inci.notification.NotificationFacade;
import com.rapid_code.inci.user.User;
import com.rapid_code.inci.user.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.GrantedAuthority;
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
    private final NotificationFacade notificationFacade;

    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new RuntimeException("No authenticated user");
        }
        String username = authentication.getName();
        return userRepository.findByEmail(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    private boolean hasRole(String role) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) return false;
        return authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(r -> r.equals(role));
    }

    @Override
    public IncidentResponse createIncident(IncidentRequest request, String reporterId) {
        User reporter = userRepository.findById(reporterId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Incident incident = factory.createIncident(request, reporter);
        Incident saved = incidentRepository.save(incident);
        // Create notification for incident creation
        notificationFacade.notifyIncidentCreated(saved);
        return mapper.toResponse(saved);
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
        User currentUser = getCurrentUser();
        boolean isEmployee = hasRole("ROLE_EMPLOYEE");
        boolean isManager = hasRole("ROLE_MANAGER");
        boolean isSupervisor = hasRole("ROLE_SUPERVISOR");

        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Incident not found"));

        if (isEmployee && !incident.getReportedBy().getId().equals(currentUser.getId())) {
            throw new RuntimeException("Access denied: Employees can only access their own incidents");
        }
        // Managers and Supervisors can access any incident
        return mapper.toResponse(incident);
    }

    public List<IncidentResponse> getAllIncidents() {
        User currentUser = getCurrentUser();
        boolean isEmployee = hasRole("ROLE_EMPLOYEE");
        boolean isManager = hasRole("ROLE_MANAGER");
        boolean isSupervisor = hasRole("ROLE_SUPERVISOR");

        List<Incident> incidents;
        if (isEmployee) {
            incidents = incidentRepository.findAll().stream()
                    .filter(i -> i.getReportedBy().getId().equals(currentUser.getId()))
                    .toList();
        } else if (isManager || isSupervisor) {
            incidents = incidentRepository.findAll();
        } else {
            incidents = List.of(); // Or throw exception if needed
        }
        return incidents.stream().map(mapper::toResponse).toList();
    }

    @Override
    public List<IncidentResponse> getAllIncidentsFiltered(String type, String severity, String status) {
        User currentUser = getCurrentUser();
        boolean isEmployee = hasRole("ROLE_EMPLOYEE");
        boolean isManager = hasRole("ROLE_MANAGER");
        boolean isSupervisor = hasRole("ROLE_SUPERVISOR");

        List<Incident> all = incidentRepository.findAll();
        if (isEmployee) {
            all = all.stream()
                .filter(i -> i.getReportedBy().getId().equals(currentUser.getId()))
                .toList();
        } else if (!(isManager || isSupervisor)) {
            all = List.of(); // Or throw exception if needed
        }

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

    @Override
    public IncidentResponse updateIncidentStatus(String id, String status) {
        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Incident not found"));

        incident.setStatus(status);
        return mapper.toResponse(incidentRepository.save(incident));
    }
}