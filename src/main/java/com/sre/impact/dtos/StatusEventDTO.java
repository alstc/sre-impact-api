package com.sre.impact.dtos;

import com.sre.impact.models.EventStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StatusEventDTO {

    private Long id;

    @NotNull(message = "Component ID is required")
    private Long componentId;

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    @NotNull(message = "Status is required")
    private EventStatus status;

    @NotNull(message = "Started at is required")
    private Instant startedAt;

    private Instant endedAt;

    @NotNull(message = "Detected at is required")
    private Instant detectedAt;

    private Instant createdAt;

    private Instant updatedAt;

    private ServiceComponentDTO component;
}
