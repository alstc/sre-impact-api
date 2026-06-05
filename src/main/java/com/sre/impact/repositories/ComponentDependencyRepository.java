package com.sre.impact.repositories;

import com.sre.impact.models.ComponentDependency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComponentDependencyRepository extends JpaRepository<ComponentDependency, Long> {
    
    List<ComponentDependency> findByComponentId(Long componentId);
    
    List<ComponentDependency> findByDependsOnId(Long dependsOnId);
    
    @Query("SELECT cd.dependsOn.id FROM ComponentDependency cd WHERE cd.component.id = :componentId")
    List<Long> findDependsOnIdsByComponentId(Long componentId);
}
