package com.sre.impact.controllers;

import com.sre.impact.models.ActionStatus;
import com.sre.impact.models.PostmortemAction;
import com.sre.impact.services.PostmortemActionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/postmortem-actions")
@RequiredArgsConstructor
public class PostmortemActionController {

    private final PostmortemActionService actionService;

    @GetMapping
    public ResponseEntity<List<PostmortemAction>> listPostmortemActions(
            @RequestParam(required = false) Long eventId,
            @RequestParam(required = false) ActionStatus status
    ) {
        return ResponseEntity.ok(actionService.listActions(eventId, status));
    }

    @PostMapping
    public ResponseEntity<PostmortemAction> createPostmortemAction(
            @RequestParam Long eventId,
            @RequestParam String title,
            @RequestParam(required = false) String description,
            @RequestParam String owner,
            @RequestParam java.time.Instant dueDate
    ) {
        PostmortemAction action = actionService.create(eventId, title, description, owner, dueDate);
        return ResponseEntity.status(HttpStatus.CREATED).body(action);
    }

    @GetMapping("/{actionId}")
    public ResponseEntity<PostmortemAction> getPostmortemAction(@PathVariable Long actionId) {
        PostmortemAction action = actionService.getAction(actionId);
        if (action == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(action);
    }

    @PutMapping("/{actionId}")
    public ResponseEntity<PostmortemAction> updatePostmortemAction(
            @PathVariable Long actionId,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) String owner,
            @RequestParam(required = false) ActionStatus status,
            @RequestParam(required = false) java.time.Instant dueDate
    ) {
        PostmortemAction action = actionService.update(actionId, title, description, owner, status, dueDate);
        if (action == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(action);
    }

    @PostMapping("/{actionId}/close")
    public ResponseEntity<PostmortemAction> closePostmortemAction(@PathVariable Long actionId) {
        PostmortemAction action = actionService.close(actionId);
        if (action == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(action);
    }

    @DeleteMapping("/{actionId}")
    public ResponseEntity<Void> deletePostmortemAction(@PathVariable Long actionId) {
        if (!actionService.delete(actionId)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/risk/{eventId}")
    public ResponseEntity<Map<String, Object>> computeRisk(@PathVariable Long eventId) {
        return ResponseEntity.ok(actionService.computeRisk(eventId));
    }

    @GetMapping("/overdue/list")
    public ResponseEntity<List<PostmortemAction>> getOverdueActions() {
        return ResponseEntity.ok(actionService.getOverdue());
    }
}
