package com.sre.impact.controllers;

import com.sre.impact.dtos.ServiceComponentDTO;
import com.sre.impact.models.ServiceComponent;
import com.sre.impact.services.ServiceComponentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/components")
@RequiredArgsConstructor
public class ServiceComponentController {

    private final ServiceComponentService componentService;

    @GetMapping
    public ResponseEntity<List<ServiceComponent>> listComponents(
            @RequestParam(defaultValue = "0") int skip,
            @RequestParam(defaultValue = "100") int limit
    ) {
        return ResponseEntity.ok(componentService.listComponents(skip, limit));
    }

    @PostMapping
    public ResponseEntity<ServiceComponent> createComponent(@Valid @RequestBody ServiceComponentDTO dto) {
        ServiceComponent component = componentService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(component);
    }

    @GetMapping("/{componentId}")
    public ResponseEntity<ServiceComponent> getComponent(@PathVariable Long componentId) {
        ServiceComponent component = componentService.getComponent(componentId);
        if (component == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(component);
    }

    @PutMapping("/{componentId}")
    public ResponseEntity<ServiceComponent> updateComponent(
            @PathVariable Long componentId,
            @Valid @RequestBody ServiceComponentDTO dto
    ) {
        ServiceComponent component = componentService.update(componentId, dto);
        if (component == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(component);
    }

    @DeleteMapping("/{componentId}")
    public ResponseEntity<Void> deleteComponent(@PathVariable Long componentId) {
        if (!componentService.delete(componentId)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{componentId}/dependencies")
    public ResponseEntity<List<Long>> getDependencyChain(@PathVariable Long componentId) {
        return ResponseEntity.ok(componentService.getDependencyChain(componentId));
    }
}
