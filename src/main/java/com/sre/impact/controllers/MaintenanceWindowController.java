package com.sre.impact.controllers;

import com.sre.impact.models.MaintenanceWindow;
import com.sre.impact.services.MaintenanceWindowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/maintenance-windows")
@RequiredArgsConstructor
public class MaintenanceWindowController {

    private final MaintenanceWindowService windowService;

    @GetMapping
    public ResponseEntity<List<MaintenanceWindow>> listMaintenanceWindows(
            @RequestParam(defaultValue = "0") int skip,
            @RequestParam(defaultValue = "100") int limit
    ) {
        return ResponseEntity.ok(windowService.listAll(skip, limit));
    }

    @PostMapping
    public ResponseEntity<MaintenanceWindow> createMaintenanceWindow(
            @RequestParam String title,
            @RequestParam(required = false) String description,
            @RequestParam Instant startTime,
            @RequestParam Instant endTime,
            @RequestParam(required = false) String affectedComponents
    ) {
        MaintenanceWindow window = windowService.create(title, description, startTime, endTime, affectedComponents);
        return ResponseEntity.status(HttpStatus.CREATED).body(window);
    }

    @GetMapping("/{windowId}")
    public ResponseEntity<MaintenanceWindow> getMaintenanceWindow(@PathVariable Long windowId) {
        MaintenanceWindow window = windowService.getWindow(windowId);
        if (window == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(window);
    }

    @PutMapping("/{windowId}")
    public ResponseEntity<MaintenanceWindow> updateMaintenanceWindow(
            @PathVariable Long windowId,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) Instant startTime,
            @RequestParam(required = false) Instant endTime,
            @RequestParam(required = false) String affectedComponents
    ) {
        MaintenanceWindow window = windowService.update(windowId, title, description, startTime, endTime, affectedComponents);
        if (window == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(window);
    }

    @DeleteMapping("/{windowId}")
    public ResponseEntity<Void> deleteMaintenanceWindow(@PathVariable Long windowId) {
        if (!windowService.delete(windowId)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
