package com.sre.impact.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComponentDependencyDTO {

    private Long id;

    @NotNull(message = "DependsOn ID is required")
    private Long dependsOnId;

    @NotBlank(message = "Dependency type is required")
    private String dependencyType;

    private java.time.Instant createdAt;
}
