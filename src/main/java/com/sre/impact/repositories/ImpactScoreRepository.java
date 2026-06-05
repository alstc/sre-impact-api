package com.sre.impact.repositories;

import com.sre.impact.models.ImpactScore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ImpactScoreRepository extends JpaRepository<ImpactScore, Long> {
    
    List<ImpactScore> findByEventId(Long eventId);
    
    List<ImpactScore> findBySeverity(String severity);
}
