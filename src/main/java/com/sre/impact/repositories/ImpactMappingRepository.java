package com.sre.impact.repositories;

import com.sre.impact.models.ImpactMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ImpactMappingRepository extends JpaRepository<ImpactMapping, Long> {
    
    List<ImpactMapping> findByComponentId(Long componentId);
    
    @Query("SELECT COUNT(im) FROM ImpactMapping im WHERE im.component.id = :componentId")
    long countByComponentId(Long componentId);
    
    List<ImpactMapping> findByCustomerSegment(String customerSegment);
}
