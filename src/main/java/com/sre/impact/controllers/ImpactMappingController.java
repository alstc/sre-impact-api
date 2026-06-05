package com.sre.impact.controllers;

import com.sre.impact.models.ImpactMapping;
import com.sre.impact.services.ImpactMappingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/impact-mappings")
@RequiredArgsConstructor
public class ImpactMappingController {

    private final ImpactMappingService mappingService;

    @GetMapping
    public ResponseEntity<List<ImpactMapping>> listImpactMappings(
            @RequestParam(required = false) Long componentId
    ) {
        if (componentId != null) {
            return ResponseEntity.ok(mappingService.listByComponent(componentId));
        }
        return ResponseEntity.ok(mappingService.listByComponent(null));
    }

    @PostMapping
    public ResponseEntity<ImpactMapping> createImpactMapping(
            @RequestParam Long componentId,
            @RequestParam String customerSegment,
            @RequestParam String feature,
            @RequestParam(required = false) String impactDescription
    ) {
        ImpactMapping mapping = mappingService.create(componentId, customerSegment, feature, impactDescription);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapping);
    }

    @GetMapping("/{mappingId}")
    public ResponseEntity<ImpactMapping> getImpactMapping(@PathVariable Long mappingId) {
        ImpactMapping mapping = mappingService.getMapping(mappingId);
        if (mapping == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(mapping);
    }

    @PutMapping("/{mappingId}")
    public ResponseEntity<ImpactMapping> updateImpactMapping(
            @PathVariable Long mappingId,
            @RequestParam(required = false) String customerSegment,
            @RequestParam(required = false) String feature,
            @RequestParam(required = false) String impactDescription
    ) {
        ImpactMapping mapping = mappingService.update(mappingId, customerSegment, feature, impactDescription);
        if (mapping == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(mapping);
    }

    @DeleteMapping("/{mappingId}")
    public ResponseEntity<Void> deleteImpactMapping(@PathVariable Long mappingId) {
        if (!mappingService.delete(mappingId)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
