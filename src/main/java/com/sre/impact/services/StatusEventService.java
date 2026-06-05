package com.sre.impact.services;

import com.sre.impact.dtos.StatusEventDTO;
import com.sre.impact.models.EventStatus;
import com.sre.impact.models.ServiceComponent;
import com.sre.impact.models.StatusEvent;
import com.sre.impact.repositories.ServiceComponentRepository;
import com.sre.impact.repositories.StatusEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class StatusEventService {

    private final StatusEventRepository eventRepository;
    private final ServiceComponentRepository componentRepository;

    @Transactional(readOnly = true)
    public List<StatusEvent> listEvents(int skip, int limit, Long componentId, EventStatus status) {
        if (componentId != null && status != null) {
            return eventRepository.findByComponentIdAndStatus(componentId, status);
        } else if (componentId != null) {
            return eventRepository.findByComponentId(componentId);
        } else if (status != null) {
            return eventRepository.findByStatus(status);
        } else {
            return eventRepository.findAll(
                org.springframework.data.domain.PageRequest.of(
                    skip / (limit > 0 ? limit : 10),
                    limit > 0 ? limit : 10
                )
            ).getContent();
        }
    }

    @Transactional(readOnly = true)
    public StatusEvent getEvent(Long id) {
        return eventRepository.findById(id).orElse(null);
    }

    public StatusEvent create(StatusEventDTO dto) {
        ServiceComponent component = componentRepository.findById(dto.getComponentId()).orElse(null);
        if (component == null) {
            throw new IllegalArgumentException("Component not found with id: " + dto.getComponentId());
        }

        StatusEvent event = StatusEvent.builder()
            .component(component)
            .title(dto.getTitle())
            .description(dto.getDescription())
            .status(dto.getStatus() != null ? dto.getStatus() : EventStatus.investigating)
            .startedAt(dto.getStartedAt())
            .endedAt(dto.getEndedAt())
            .detectedAt(dto.getDetectedAt() != null ? dto.getDetectedAt() : Instant.now())
            .build();

        return eventRepository.save(event);
    }

    public StatusEvent update(Long id, StatusEventDTO dto) {
        StatusEvent event = eventRepository.findById(id).orElse(null);
        if (event == null) {
            return null;
        }

        if (dto.getTitle() != null) {
            event.setTitle(dto.getTitle());
        }
        if (dto.getDescription() != null) {
            event.setDescription(dto.getDescription());
        }
        if (dto.getStatus() != null) {
            event.setStatus(dto.getStatus());
        }
        if (dto.getStartedAt() != null) {
            event.setStartedAt(dto.getStartedAt());
        }
        if (dto.getEndedAt() != null) {
            event.setEndedAt(dto.getEndedAt());
        }

        return eventRepository.save(event);
    }

    public StatusEvent transitionStatus(Long id, EventStatus newStatus) {
        StatusEvent event = eventRepository.findById(id).orElse(null);
        if (event == null) {
            return null;
        }

        event.setStatus(newStatus);
        if (newStatus == EventStatus.resolved && event.getEndedAt() == null) {
            event.setEndedAt(Instant.now());
        }

        return eventRepository.save(event);
    }

    public boolean delete(Long id) {
        if (!eventRepository.existsById(id)) {
            return false;
        }
        eventRepository.deleteById(id);
        return true;
    }

    @Transactional(readOnly = true)
    public List<StatusEvent> getActiveEvents() {
        return eventRepository.findActiveEvents();
    }
}
