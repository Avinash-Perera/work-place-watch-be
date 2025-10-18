package com.rapid_code.inci.incidet;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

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
}