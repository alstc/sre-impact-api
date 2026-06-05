package com.sre.impact.repositories;

import com.sre.impact.models.StatusSnapshot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StatusSnapshotRepository extends JpaRepository<StatusSnapshot, Long> {
    
    List<StatusSnapshot> findByEventId(Long eventId);
    
    List<StatusSnapshot> findByEventIdOrderBySnapshotAtDesc(Long eventId);
}
