package com.rapid_code.inci.incidet;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class IncidentResponse {
    private String id;
    private String title;
    private String description;
    private String type;
    private String severity;
    private String status;
    private String location;
    private String reportedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<CommentResponse> comments;
    private List<ActionItemResponse> actionItems;
}

@Data
@Builder
class CommentResponse {
    private String id;
    private String content;
    private String author;
    private LocalDateTime createdAt;
}

@Data
@Builder
class ActionItemResponse {
    private String id;
    private String description;
    private String assignedTo;
    private String createdBy;
    private String status;
    private String notes;
    private LocalDateTime dueDate;
    private LocalDateTime createdAt;
}