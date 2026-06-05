package com.sre.impact.controllers;

import com.sre.impact.models.StatusSnapshot;
import com.sre.impact.services.StatusSnapshotService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/status-snapshots")
@RequiredArgsConstructor
public class StatusSnapshotController {

    private final StatusSnapshotService snapshotService;

    @GetMapping
    public ResponseEntity<List<StatusSnapshot>> listStatusSnapshots(
            @RequestParam(required = false) Long eventId
    ) {
        if (eventId != null) {
            return ResponseEntity.ok(snapshotService.listByEvent(eventId));
        }
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/by-event/{eventId}")
    public ResponseEntity<List<StatusSnapshot>> listSnapshotsByEvent(@PathVariable Long eventId) {
        return ResponseEntity.ok(snapshotService.listByEvent(eventId));
    }

    @PostMapping
    public ResponseEntity<StatusSnapshot> createStatusSnapshot(
            @RequestParam Long eventId,
            @RequestParam Instant snapshotAt,
            @RequestParam(required = false) String componentState,
            @RequestParam(required = false) String eventState,
            @RequestParam(required = false) String impactSummary
    ) {
        StatusSnapshot snapshot = snapshotService.create(
            eventId, snapshotAt, componentState, eventState, impactSummary
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(snapshot);
    }

    @PostMapping("/capture/{eventId}")
    public ResponseEntity<StatusSnapshot> captureSnapshot(@PathVariable Long eventId) {
        StatusSnapshot snapshot = snapshotService.captureSnapshot(eventId);
        if (snapshot == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(snapshot);
    }

    @GetMapping("/{snapshotId}")
    public ResponseEntity<StatusSnapshot> getStatusSnapshot(@PathVariable Long snapshotId) {
        StatusSnapshot snapshot = snapshotService.getSnapshot(snapshotId);
        if (snapshot == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(snapshot);
    }

    @DeleteMapping("/{snapshotId}")
    public ResponseEntity<Void> deleteStatusSnapshot(@PathVariable Long snapshotId) {
        if (!snapshotService.delete(snapshotId)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
