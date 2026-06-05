package com.sre.impact.dtos;

import com.sre.impact.models.ActionStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PostmortemActionDTO {

    private Long id;

    @NotNull(message = "Event ID is required")
    private Long eventId;

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    @NotBlank(message = "Owner is required")
    private String owner;

    @NotNull(message = "Status is required")
    private ActionStatus status;

    @NotNull(message = "Due date is required")
    private Instant dueDate;

    private Instant closedAt;

    private Instant createdAt;

    private Instant updatedAt;
}
