package com.sre.impact.repositories;

import com.sre.impact.models.ServiceComponent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ServiceComponentRepository extends JpaRepository<ServiceComponent, Long> {
    
    Optional<ServiceComponent> findByName(String name);
    
    List<ServiceComponent> findByLevel(String level);
    
    @Query("SELECT sc FROM ServiceComponent sc LEFT JOIN FETCH sc.dependencies WHERE sc.id = :id")
    Optional<ServiceComponent> findByIdWithDependencies(Long id);
}
