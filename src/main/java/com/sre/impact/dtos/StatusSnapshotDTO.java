package com.sre.impact.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StatusSnapshotDTO {

    private Long id;

    @NotNull(message = "Event ID is required")
    private Long eventId;

    @NotNull(message = "Snapshot at is required")
    private Instant snapshotAt;

    private String componentState;

    private String eventState;

    private String impactSummary;

    private Instant createdAt;
}
