package com.sre.impact.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "impact_scores")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ImpactScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private StatusEvent event;

    @Column(nullable = false, precision = 10, scale = 2)
    private Double score;

    @Column(nullable = false, length = 10)
    private String severity;

    @Column(columnDefinition = "TEXT")
    private String reason;

    @Column(name = "component_level", nullable = false, length = 20)
    private String componentLevel;

    @Column(name = "duration_minutes", nullable = false)
    private Double durationMinutes;

    @Column(name = "customer_segment_count", nullable = false)
    private Integer customerSegmentCount;

    @Column(name = "in_peak_window", nullable = false)
    private Boolean inPeakWindow;

    @Column(name = "in_maintenance_window", nullable = false)
    private Boolean inMaintenanceWindow;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
    }
}
