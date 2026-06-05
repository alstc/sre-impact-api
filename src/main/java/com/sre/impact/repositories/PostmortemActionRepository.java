package com.sre.impact.repositories;

import com.sre.impact.models.ActionStatus;
import com.sre.impact.models.PostmortemAction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface PostmortemActionRepository extends JpaRepository<PostmortemAction, Long> {
    
    List<PostmortemAction> findByEventId(Long eventId);
    
    List<PostmortemAction> findByStatus(ActionStatus status);
    
    List<PostmortemAction> findByEventIdAndStatus(Long eventId, ActionStatus status);
    
    @Query("SELECT pa FROM PostmortemAction pa WHERE pa.dueDate < :now AND pa.status NOT IN ('closed', 'cancelled')")
    List<PostmortemAction> findOverdue(Instant now);
}
