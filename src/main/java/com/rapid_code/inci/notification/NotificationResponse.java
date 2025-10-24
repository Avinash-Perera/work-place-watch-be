package com.rapid_code.inci.notification;

import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class NotificationResponse {
    String id;
    String type;
    String message;
    String incidentId;
    String commentId;
    LocalDateTime createdAt;
}

