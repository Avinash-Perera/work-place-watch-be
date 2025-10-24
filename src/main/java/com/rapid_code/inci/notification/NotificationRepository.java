package com.rapid_code.inci.notification;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, String> {
    List<Notification> findAllByOrderByCreatedAtDesc();
    List<Notification> findByTypeAndIncident_ReportedBy_IdOrderByCreatedAtDesc(NotificationType type, String reporterId);
}

