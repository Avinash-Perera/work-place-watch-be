package com.rapid_code.inci.incidet;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ActionItemRequest {
    private String description;
    private String assignedToId;
    private String createdById;
    private String notes;
    private String status;
    private LocalDateTime dueDate;
}