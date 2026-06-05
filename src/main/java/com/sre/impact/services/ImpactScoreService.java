package com.sre.impact.services;

import com.sre.impact.dtos.ImpactScoreDTO;
import com.sre.impact.models.ImpactScore;
import com.sre.impact.models.StatusEvent;
import com.sre.impact.repositories.ImpactScoreRepository;
import com.sre.impact.repositories.StatusEventRepository;
import com.sre.impact.utils.ImpactCalculator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional
public class ImpactScoreService {

    private final ImpactScoreRepository scoreRepository;
    private final StatusEventRepository eventRepository;
    private final ImpactMappingService mappingService;
    private final MaintenanceWindowService windowService;
    private final ImpactCalculator impactCalculator;

    @Transactional(readOnly = true)
    public List<ImpactScore> listByEvent(Long eventId) {
        return scoreRepository.findByEventId(eventId);
    }

    @Transactional(readOnly = true)
    public ImpactScore getScore(Long id) {
        return scoreRepository.findById(id).orElse(null);
    }

    public ImpactScore calculateAndSave(Long eventId) {
        StatusEvent event = eventRepository.findById(eventId).orElse(null);
        if (event == null || event.getComponent() == null) {
            return null;
        }

        double durationMinutes;
        if (event.getEndedAt() != null && event.getStartedAt() != null) {
            durationMinutes = Duration.between(event.getStartedAt(), event.getEndedAt()).toMinutes();
        } else {
            durationMinutes = Duration.between(event.getStartedAt(), Instant.now()).toMinutes();
        }

        long segmentCount = mappingService.countByComponent(event.getComponent().getId());

        boolean inPeak = false;
        int startHour = event.getStartedAt().atZone(java.time.ZoneId.systemDefault()).getHour();
        if ((startHour >= 9 && startHour <= 11) || (startHour >= 14 && startHour <= 16)) {
            inPeak = true;
        }

        boolean inMaintenance = !windowService.getActiveAt(event.getStartedAt()).isEmpty();

        Map<String, Object> result = impactCalculator.calculateImpactScore(
            event.getComponent().getLevel(),
            durationMinutes,
            (int) segmentCount,
            inPeak,
            inMaintenance
        );

        ImpactScore score = ImpactScore.builder()
            .event(event)
            .score((Double) result.get("score"))
            .severity((String) result.get("severity"))
            .reason((String) result.get("reason"))
            .componentLevel(event.getComponent().getLevel().name())
            .durationMinutes(durationMinutes)
            .customerSegmentCount((int) segmentCount)
            .inPeakWindow(inPeak)
            .inMaintenanceWindow(inMaintenance)
            .build();

        return scoreRepository.save(score);
    }

    public ImpactScore createManual(ImpactScoreDTO dto) {
        StatusEvent event = eventRepository.findById(dto.getEventId()).orElse(null);
        if (event == null) {
            throw new IllegalArgumentException("Event not found with id: " + dto.getEventId());
        }

        ImpactScore score = ImpactScore.builder()
            .event(event)
            .score(dto.getScore())
            .severity(dto.getSeverity())
            .reason(dto.getReason())
            .componentLevel(dto.getComponentLevel())
            .durationMinutes(dto.getDurationMinutes())
            .customerSegmentCount(dto.getCustomerSegmentCount())
            .inPeakWindow(dto.getInPeakWindow())
            .inMaintenanceWindow(dto.getInMaintenanceWindow())
            .build();

        return scoreRepository.save(score);
    }

    public boolean delete(Long id) {
        if (!scoreRepository.existsById(id)) {
            return false;
        }
        scoreRepository.deleteById(id);
        return true;
    }
}
