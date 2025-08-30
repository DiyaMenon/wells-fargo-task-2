package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long auditId;

    @ManyToOne
    @JoinColumn(name = "advisor_id", nullable = false)
    private Advisor advisor;

    @Column(nullable = false)
    private String entityType;

    @Column(nullable = false)
    private Long entityId;

    @Column(nullable = false)
    private String action;

    @Column(nullable = false)
    private LocalDateTime changedAt;

    private String chargeSummary;

    public AuditLog() {
    }

    public AuditLog(Advisor advisor, String entityType, Long entityId, String action, String chargeSummary) {
        this.advisor = advisor;
        this.entityType = entityType;
        this.entityId = entityId;
        this.action = action;
        this.chargeSummary = chargeSummary;
        this.changedAt = LocalDateTime.now();
    }
}
