package com.sre.impact.repositories;

import com.sre.impact.models.MaintenanceWindow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface MaintenanceWindowRepository extends JpaRepository<MaintenanceWindow, Long> {
    
    @Query("SELECT mw FROM MaintenanceWindow mw WHERE mw.startTime <= :time AND mw.endTime >= :time")
    List<MaintenanceWindow> findActiveAt(Instant time);
    
    @Query("SELECT mw FROM MaintenanceWindow mw WHERE mw.startTime >= :startTime AND mw.startTime <= :endTime")
    List<MaintenanceWindow> findBetween(Instant startTime, Instant endTime);
}
