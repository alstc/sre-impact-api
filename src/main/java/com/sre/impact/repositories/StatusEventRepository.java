package com.sre.impact.repositories;

import com.sre.impact.models.EventStatus;
import com.sre.impact.models.StatusEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
public interface StatusEventRepository extends JpaRepository<StatusEvent, Long> {
    
    List<StatusEvent> findByComponentId(Long componentId);
    
    List<StatusEvent> findByStatus(EventStatus status);
    
    List<StatusEvent> findByComponentIdAndStatus(Long componentId, EventStatus status);
    
    @Query("SELECT se FROM StatusEvent se WHERE se.status IN :statuses")
    List<StatusEvent> findByStatusIn(List<EventStatus> statuses);
    
    @Query("SELECT se FROM StatusEvent se WHERE se.endedAt IS NULL")
    List<StatusEvent> findActiveEvents();
    
    @Query("SELECT se FROM StatusEvent se WHERE se.startedAt >= :startTime")
    List<StatusEvent> findEventsAfter(Instant startTime);
}
