package com.rapid_code.inci.notification;

import com.rapid_code.inci.incidet.Incident;
import com.rapid_code.inci.incidet.IncidentComment;
import com.rapid_code.inci.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationFacade {

    private final NotificationRepository repository;

    public void notifyIncidentCreated(final Incident incident) {
        final Notification n = Notification.builder()
                .type(NotificationType.INCIDENT_CREATED)
                .message("Incident created: " + incident.getTitle())
                .incident(incident)
                .build();
        repository.save(n);
    }

    public void notifyCommentAdded(final Incident incident, final IncidentComment comment) {
        final Notification n = Notification.builder()
                .type(NotificationType.COMMENT_ADDED)
                .message("Comment added on incident: " + incident.getTitle())
                .incident(incident)
                .comment(comment)
                .build();
        repository.save(n);
    }

    public List<NotificationResponse> listForUser(final User user) {
        final boolean isManager = hasAuthority(user, "ROLE_MANAGER");
        final boolean isSupervisor = hasAuthority(user, "ROLE_SUPERVISOR");
        final boolean isEmployee = hasAuthority(user, "ROLE_EMPLOYEE");

        List<Notification> list;
        if (isManager || isSupervisor) {
            // Managers and Supervisors see ALL notifications
            list = repository.findAllByOrderByCreatedAtDesc();
        } else if (isEmployee) {
            // Employees see ONLY comment notifications on their own incidents
            list = repository.findByTypeAndIncident_ReportedBy_IdOrderByCreatedAtDesc(
                    NotificationType.COMMENT_ADDED,
                    user.getId()
            );
        } else {
            list = List.of();
        }

        return list.stream().map(this::toResponse).toList();
    }

    private boolean hasAuthority(final User user, final String role) {
        return user.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(role::equals);
    }

    private NotificationResponse toResponse(final Notification n) {
        return NotificationResponse.builder()
                .id(n.getId())
                .type(n.getType().name())
                .message(n.getMessage())
                .incidentId(n.getIncident() != null ? n.getIncident().getId() : null)
                .commentId(n.getComment() != null ? n.getComment().getId() : null)
                .createdAt(n.getCreatedAt())
                .build();
    }
}

