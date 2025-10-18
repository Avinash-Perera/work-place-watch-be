package com.rapid_code.inci.incidet;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.rapid_code.inci.user.User;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Getter @Setter @Builder
@NoArgsConstructor @AllArgsConstructor
@Table(name = "INCIDENT_AUDIT_LOGS")
public class AuditLogEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String action;

    @Column(nullable = false)
    private String details;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "performed_by_id")
    private User performedBy;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "incident_id")
    @JsonBackReference("incident-audit")
    @ToString.Exclude @EqualsAndHashCode.Exclude
    private Incident incident;

}
