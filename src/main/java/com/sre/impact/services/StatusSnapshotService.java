package com.sre.impact.services;

import com.sre.impact.models.StatusSnapshot;
import com.sre.impact.models.StatusEvent;
import com.sre.impact.repositories.StatusSnapshotRepository;
import com.sre.impact.repositories.StatusEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class StatusSnapshotService {

    private final StatusSnapshotRepository snapshotRepository;
    private final StatusEventRepository eventRepository;

    @Transactional(readOnly = true)
    public List<StatusSnapshot> listByEvent(Long eventId) {
        return snapshotRepository.findByEventId(eventId);
    }

    @Transactional(readOnly = true)
    public StatusSnapshot getSnapshot(Long id) {
        return snapshotRepository.findById(id).orElse(null);
    }

    public StatusSnapshot create(Long eventId, Instant snapshotAt, String componentState, String eventState, String impactSummary) {
        StatusEvent event = eventRepository.findById(eventId).orElse(null);
        if (event == null) {
            throw new IllegalArgumentException("Event not found with id: " + eventId);
        }

        StatusSnapshot snapshot = StatusSnapshot.builder()
            .event(event)
            .snapshotAt(snapshotAt)
            .componentState(componentState)
            .eventState(eventState)
            .impactSummary(impactSummary)
            .build();

        return snapshotRepository.save(snapshot);
    }

    public StatusSnapshot captureSnapshot(Long eventId) {
        StatusEvent event = eventRepository.findById(eventId).orElse(null);
        if (event == null) {
            return null;
        }

        String componentState = String.format(
            "{\"component_id\": %d, \"component_name\": \"%s\", \"component_level\": \"%s\", \"owner\": \"%s\"}",
            event.getComponent() != null ? event.getComponent().getId() : null,
            event.getComponent() != null ? event.getComponent().getName() : "N/A",
            event.getComponent() != null ? event.getComponent().getLevel().name() : "N/A",
            event.getComponent() != null && event.getComponent().getOwner() != null ? event.getComponent().getOwner() : "N/A"
        );

        String eventState = String.format(
            "{\"event_id\": %d, \"title\": \"%s\", \"status\": \"%s\", \"started_at\": \"%s\", \"ended_at\": \"%s\"}",
            event.getId(),
            event.getTitle(),
            event.getStatus().name(),
            event.getStartedAt() != null ? event.getStartedAt().toString() : "N/A",
            event.getEndedAt() != null ? event.getEndedAt().toString() : "null"
        );

        String impactSummary = "Snapshot at event start: " + event.getTitle();

        StatusSnapshot snapshot = StatusSnapshot.builder()
            .event(event)
            .snapshotAt(event.getStartedAt())
            .componentState(componentState)
            .eventState(eventState)
            .impactSummary(impactSummary)
            .build();

        return snapshotRepository.save(snapshot);
    }

    public boolean delete(Long id) {
        if (!snapshotRepository.existsById(id)) {
            return false;
        }
        snapshotRepository.deleteById(id);
        return true;
    }
}
