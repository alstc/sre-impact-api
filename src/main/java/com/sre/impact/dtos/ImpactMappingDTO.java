package com.sre.impact.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ImpactMappingDTO {

    private Long id;

    @NotNull(message = "Component ID is required")
    private Long componentId;

    @NotBlank(message = "Customer segment is required")
    private String customerSegment;

    @NotBlank(message = "Feature is required")
    private String feature;

    private String impactDescription;

    private Instant createdAt;

    private Instant updatedAt;

    private ServiceComponentDTO component;
}
