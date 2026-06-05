package com.sre.impact.controllers;

import com.sre.impact.dtos.ImpactScoreDTO;
import com.sre.impact.models.ImpactScore;
import com.sre.impact.services.ImpactScoreService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/impact-scores")
@RequiredArgsConstructor
public class ImpactScoreController {

    private final ImpactScoreService scoreService;

    @GetMapping
    public ResponseEntity<List<ImpactScore>> listImpactScores(
            @RequestParam(required = false) Long eventId
    ) {
        if (eventId != null) {
            return ResponseEntity.ok(scoreService.listByEvent(eventId));
        }
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/by-event/{eventId}")
    public ResponseEntity<List<ImpactScore>> listScoresByEvent(@PathVariable Long eventId) {
        return ResponseEntity.ok(scoreService.listByEvent(eventId));
    }

    @PostMapping("/calculate/{eventId}")
    public ResponseEntity<ImpactScore> calculateImpactScore(@PathVariable Long eventId) {
        ImpactScore score = scoreService.calculateAndSave(eventId);
        if (score == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(score);
    }

    @PostMapping
    public ResponseEntity<ImpactScore> createManualScore(@Valid @RequestBody ImpactScoreDTO dto) {
        ImpactScore score = scoreService.createManual(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(score);
    }

    @GetMapping("/{scoreId}")
    public ResponseEntity<ImpactScore> getImpactScore(@PathVariable Long scoreId) {
        ImpactScore score = scoreService.getScore(scoreId);
        if (score == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(score);
    }

    @DeleteMapping("/{scoreId}")
    public ResponseEntity<Void> deleteImpactScore(@PathVariable Long scoreId) {
        if (!scoreService.delete(scoreId)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
