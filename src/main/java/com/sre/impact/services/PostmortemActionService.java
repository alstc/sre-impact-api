package com.sre.impact.services;

import com.sre.impact.models.ActionStatus;
import com.sre.impact.models.PostmortemAction;
import com.sre.impact.models.StatusEvent;
import com.sre.impact.repositories.PostmortemActionRepository;
import com.sre.impact.repositories.StatusEventRepository;
import com.sre.impact.utils.ImpactCalculator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional
public class PostmortemActionService {

    private final PostmortemActionRepository actionRepository;
    private final StatusEventRepository eventRepository;

    @Transactional(readOnly = true)
    public List<PostmortemAction> listByEvent(Long eventId) {
        return actionRepository.findByEventId(eventId);
    }

    @Transactional(readOnly = true)
    public List<PostmortemAction> listActions(Long eventId, ActionStatus status) {
        if (eventId != null && status != null) {
            return actionRepository.findByEventIdAndStatus(eventId, status);
        } else if (eventId != null) {
            return actionRepository.findByEventId(eventId);
        } else if (status != null) {
            return actionRepository.findByStatus(status);
        } else {
            return actionRepository.findAll();
        }
    }

    @Transactional(readOnly = true)
    public PostmortemAction getAction(Long id) {
        return actionRepository.findById(id).orElse(null);
    }

    public PostmortemAction create(Long eventId, String title, String description, String owner, Instant dueDate) {
        StatusEvent event = eventRepository.findById(eventId).orElse(null);
        if (event == null) {
            throw new IllegalArgumentException("Event not found with id: " + eventId);
        }

        PostmortemAction action = PostmortemAction.builder()
            .event(event)
            .title(title)
            .description(description)
            .owner(owner)
            .status(ActionStatus.open)
            .dueDate(dueDate)
            .build();

        return actionRepository.save(action);
    }

    public PostmortemAction update(Long id, String title, String description, String owner, ActionStatus status, Instant dueDate) {
        PostmortemAction action = actionRepository.findById(id).orElse(null);
        if (action == null) {
            return null;
        }

        if (title != null) {
            action.setTitle(title);
        }
        if (description != null) {
            action.setDescription(description);
        }
        if (owner != null) {
            action.setOwner(owner);
        }
        if (status != null) {
            action.setStatus(status);
        }
        if (dueDate != null) {
            action.setDueDate(dueDate);
        }

        return actionRepository.save(action);
    }

    public PostmortemAction close(Long id) {
        PostmortemAction action = actionRepository.findById(id).orElse(null);
        if (action == null) {
            return null;
        }

        action.setStatus(ActionStatus.closed);
        action.setClosedAt(Instant.now());

        return actionRepository.save(action);
    }

    public boolean delete(Long id) {
        if (!actionRepository.existsById(id)) {
            return false;
        }
        actionRepository.deleteById(id);
        return true;
    }

    @Transactional(readOnly = true)
    public Map<String, Object> computeRisk(Long eventId) {
        List<PostmortemAction> actions = actionRepository.findByEventId(eventId);
        return ImpactCalculator.computePostmortemRisk(actions);
    }

    @Transactional(readOnly = true)
    public List<PostmortemAction> getOverdue() {
        return actionRepository.findOverdue(Instant.now());
    }
}
