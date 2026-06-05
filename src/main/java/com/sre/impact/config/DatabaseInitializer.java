package com.sre.impact.config;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.Statement;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class DatabaseInitializer {

    private final DataSource dataSource;

    @PostConstruct
    public void init() {
        log.info("Initializing database tables...");
        try (Connection connection = dataSource.getConnection()) {
            Statement statement = connection.createStatement();
            
            try {
                statement.execute("""
                    CREATE TABLE IF NOT EXISTS service_components (
                        id BIGSERIAL PRIMARY KEY,
                        name VARCHAR(255) NOT NULL UNIQUE,
                        level VARCHAR(20) NOT NULL,
                        description TEXT,
                        owner VARCHAR(255),
                        created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
                    )
                """);
                
                statement.execute("""
                    CREATE TABLE IF NOT EXISTS component_dependencies (
                        id BIGSERIAL PRIMARY KEY,
                        component_id BIGINT NOT NULL REFERENCES service_components(id) ON DELETE CASCADE,
                        depends_on_id BIGINT NOT NULL REFERENCES service_components(id) ON DELETE CASCADE,
                        dependency_type VARCHAR(50) NOT NULL,
                        created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
                    )
                """);
                
                statement.execute("""
                    CREATE TABLE IF NOT EXISTS status_events (
                        id BIGSERIAL PRIMARY KEY,
                        component_id BIGINT NOT NULL REFERENCES service_components(id) ON DELETE CASCADE,
                        title VARCHAR(255) NOT NULL,
                        description TEXT,
                        status VARCHAR(20) NOT NULL,
                        started_at TIMESTAMP WITH TIME ZONE NOT NULL,
                        ended_at TIMESTAMP WITH TIME ZONE,
                        detected_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
                    )
                """);
                
                statement.execute("""
                    CREATE TABLE IF NOT EXISTS impact_mappings (
                        id BIGSERIAL PRIMARY KEY,
                        component_id BIGINT NOT NULL REFERENCES service_components(id) ON DELETE CASCADE,
                        customer_segment VARCHAR(255) NOT NULL,
                        feature VARCHAR(255) NOT NULL,
                        impact_description TEXT,
                        created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
                    )
                """);
                
                statement.execute("""
                    CREATE TABLE IF NOT EXISTS impact_scores (
                        id BIGSERIAL PRIMARY KEY,
                        event_id BIGINT NOT NULL REFERENCES status_events(id) ON DELETE CASCADE,
                        score DOUBLE PRECISION NOT NULL,
                        severity VARCHAR(10) NOT NULL,
                        reason TEXT,
                        component_level VARCHAR(20) NOT NULL,
                        duration_minutes DOUBLE PRECISION NOT NULL,
                        customer_segment_count INTEGER NOT NULL DEFAULT 0,
                        in_peak_window BOOLEAN NOT NULL DEFAULT FALSE,
                        in_maintenance_window BOOLEAN NOT NULL DEFAULT FALSE,
                        created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
                    )
                """);
                
                statement.execute("""
                    CREATE TABLE IF NOT EXISTS maintenance_windows (
                        id BIGSERIAL PRIMARY KEY,
                        title VARCHAR(255) NOT NULL,
                        description TEXT,
                        start_time TIMESTAMP WITH TIME ZONE NOT NULL,
                        end_time TIMESTAMP WITH TIME ZONE NOT NULL,
                        affected_components TEXT,
                        created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
                    )
                """);
                
                statement.execute("""
                    CREATE TABLE IF NOT EXISTS postmortem_actions (
                        id BIGSERIAL PRIMARY KEY,
                        event_id BIGINT NOT NULL REFERENCES status_events(id) ON DELETE CASCADE,
                        title VARCHAR(255) NOT NULL,
                        description TEXT,
                        owner VARCHAR(255) NOT NULL,
                        status VARCHAR(20) NOT NULL,
                        due_date TIMESTAMP WITH TIME ZONE NOT NULL,
                        closed_at TIMESTAMP WITH TIME ZONE,
                        created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
                    )
                """);
                
                statement.execute("""
                    CREATE TABLE IF NOT EXISTS status_snapshots (
                        id BIGSERIAL PRIMARY KEY,
                        event_id BIGINT NOT NULL REFERENCES status_events(id) ON DELETE CASCADE,
                        snapshot_at TIMESTAMP WITH TIME ZONE NOT NULL,
                        component_state JSONB,
                        event_state JSONB,
                        impact_summary TEXT,
                        created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
                    )
                """);
                
                log.info("Database tables initialized successfully");
            } finally {
                statement.close();
            }
        } catch (Exception e) {
            log.error("Failed to initialize database", e);
            throw new RuntimeException("Failed to initialize database", e);
        }
    }
}
