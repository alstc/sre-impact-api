package com.sre.impact.dtos;

import com.sre.impact.models.ComponentLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceComponentDTO {

    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Level is required")
    private ComponentLevel level;

    private String description;

    private String owner;

    private java.time.Instant createdAt;

    private java.time.Instant updatedAt;
}
