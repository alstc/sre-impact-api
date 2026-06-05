package com.sre.impact.controllers;

import com.sre.impact.dtos.StatusEventDTO;
import com.sre.impact.models.EventStatus;
import com.sre.impact.models.StatusEvent;
import com.sre.impact.services.StatusEventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class StatusEventController {

    private final StatusEventService eventService;

    @GetMapping
    public ResponseEntity<List<StatusEvent>> listEvents(
            @RequestParam(defaultValue = "0") int skip,
            @RequestParam(defaultValue = "100") int limit,
            @RequestParam(required = false) Long componentId,
            @RequestParam(required = false) EventStatus status
    ) {
        return ResponseEntity.ok(eventService.listEvents(skip, limit, componentId, status));
    }

    @PostMapping
    public ResponseEntity<StatusEvent> createEvent(@Valid @RequestBody StatusEventDTO dto) {
        StatusEvent event = eventService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(event);
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<StatusEvent> getEvent(@PathVariable Long eventId) {
        StatusEvent event = eventService.getEvent(eventId);
        if (event == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(event);
    }

    @PutMapping("/{eventId}")
    public ResponseEntity<StatusEvent> updateEvent(
            @PathVariable Long eventId,
            @Valid @RequestBody StatusEventDTO dto
    ) {
        StatusEvent event = eventService.update(eventId, dto);
        if (event == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(event);
    }

    @PostMapping("/{eventId}/transition")
    public ResponseEntity<StatusEvent> transitionEvent(
            @PathVariable Long eventId,
            @RequestParam EventStatus newStatus
    ) {
        StatusEvent event = eventService.transitionStatus(eventId, newStatus);
        if (event == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(event);
    }

    @DeleteMapping("/{eventId}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long eventId) {
        if (!eventService.delete(eventId)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/active/now")
    public ResponseEntity<List<StatusEvent>> getActiveEvents() {
        return ResponseEntity.ok(eventService.getActiveEvents());
    }
}
