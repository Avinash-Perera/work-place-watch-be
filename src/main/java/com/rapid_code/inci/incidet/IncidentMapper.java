package com.rapid_code.inci.incidet;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class IncidentMapper {

    public IncidentResponse toResponse(Incident incident) {
        List<CommentResponse> comments = incident.getComments() != null ?
            incident.getComments().stream()
                .map(this::toCommentResponse)
                .toList() : Collections.emptyList();

        List<ActionItemResponse> actionItems = incident.getActionItems() != null ?
            incident.getActionItems().stream()
                .map(this::toActionItemResponse)
                .toList() : Collections.emptyList();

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
                .comments(comments)
                .actionItems(actionItems)
                .build();
    }

    private CommentResponse toCommentResponse(IncidentComment comment) {
        return CommentResponse.builder()
                .id(comment.getId())
                .content(comment.getContent())
                .author(comment.getAuthor() != null ? comment.getAuthor().getFullName() : null)
                .createdAt(comment.getCreatedAt())
                .build();
    }

    private ActionItemResponse toActionItemResponse(IncidentActionItem actionItem) {
        return ActionItemResponse.builder()
                .id(actionItem.getId())
                .description(actionItem.getDescription())
                .assignedTo(actionItem.getAssignedTo() != null ? actionItem.getAssignedTo().getFullName() : null)
                .createdBy(actionItem.getCreatedBy() != null ? actionItem.getCreatedBy().getFullName() : null)
                .status(actionItem.getStatus())
                .notes(actionItem.getNotes())
                .dueDate(actionItem.getDueDate())
                .createdAt(actionItem.getCreatedAt())
                .build();
    }
}
