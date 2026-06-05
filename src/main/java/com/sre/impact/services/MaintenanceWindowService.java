package com.sre.impact.services;

import com.sre.impact.models.MaintenanceWindow;
import com.sre.impact.repositories.MaintenanceWindowRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MaintenanceWindowService {

    private final MaintenanceWindowRepository windowRepository;

    @Transactional(readOnly = true)
    public List<MaintenanceWindow> listAll(int skip, int limit) {
        return windowRepository.findAll(
            org.springframework.data.domain.PageRequest.of(
                skip / (limit > 0 ? limit : 10),
                limit > 0 ? limit : 10
            )
        ).getContent();
    }

    @Transactional(readOnly = true)
    public MaintenanceWindow getWindow(Long id) {
        return windowRepository.findById(id).orElse(null);
    }

    @Transactional(readOnly = true)
    public List<MaintenanceWindow> getActiveAt(Instant time) {
        return windowRepository.findActiveAt(time);
    }

    @Transactional(readOnly = true)
    public List<MaintenanceWindow> getBetween(Instant startTime, Instant endTime) {
        return windowRepository.findBetween(startTime, endTime);
    }

    public MaintenanceWindow create(String title, String description, Instant startTime, Instant endTime, String affectedComponents) {
        MaintenanceWindow window = MaintenanceWindow.builder()
            .title(title)
            .description(description)
            .startTime(startTime)
            .endTime(endTime)
            .affectedComponents(affectedComponents)
            .build();

        return windowRepository.save(window);
    }

    public MaintenanceWindow update(Long id, String title, String description, Instant startTime, Instant endTime, String affectedComponents) {
        MaintenanceWindow window = windowRepository.findById(id).orElse(null);
        if (window == null) {
            return null;
        }

        if (title != null) {
            window.setTitle(title);
        }
        if (description != null) {
            window.setDescription(description);
        }
        if (startTime != null) {
            window.setStartTime(startTime);
        }
        if (endTime != null) {
            window.setEndTime(endTime);
        }
        if (affectedComponents != null) {
            window.setAffectedComponents(affectedComponents);
        }

        return windowRepository.save(window);
    }

    public boolean delete(Long id) {
        if (!windowRepository.existsById(id)) {
            return false;
        }
        windowRepository.deleteById(id);
        return true;
    }
}
