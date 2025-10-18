package com.rapid_code.inci.incidet;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.rapid_code.inci.user.User;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import java.time.LocalDateTime;

@Entity
@Getter @Setter @Builder
@NoArgsConstructor @AllArgsConstructor
@Table(name = "INCIDENT_ACTION_ITEMS")
public class IncidentActionItem {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_to_id")
    private User assignedTo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by_id")
    private User createdBy;

    private String status; // PENDING, IN_PROGRESS, COMPLETED
    private String notes;
    private LocalDateTime dueDate;
    @CreatedDate
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "incident_id")
    @JsonBackReference("incident-action-items")
    @ToString.Exclude @EqualsAndHashCode.Exclude
    private Incident incident;
}