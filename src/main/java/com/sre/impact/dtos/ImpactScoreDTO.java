package com.sre.impact.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ImpactScoreDTO {

    private Long id;

    @NotNull(message = "Event ID is required")
    private Long eventId;

    @NotNull(message = "Score is required")
    private Double score;

    @NotBlank(message = "Severity is required")
    private String severity;

    private String reason;

    @NotBlank(message = "Component level is required")
    private String componentLevel;

    @NotNull(message = "Duration minutes is required")
    private Double durationMinutes;

    @NotNull(message = "Customer segment count is required")
    private Integer customerSegmentCount;

    @NotNull(message = "In peak window is required")
    private Boolean inPeakWindow;

    @NotNull(message = "In maintenance window is required")
    private Boolean inMaintenanceWindow;

    private Instant createdAt;
}
