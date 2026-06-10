package com.f1analytics.f1telemetry.repository;

import com.f1analytics.f1telemetry.model.TelemetryRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TelemetryRepository extends JpaRepository<TelemetryRecord,Long> {
}
