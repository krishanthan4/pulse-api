package com.sprinsec.pulse_api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sprinsec.pulse_api.entity.Incident;

public interface IncidentRepository extends JpaRepository<Incident, Long> {
    Optional<Incident> findByMonitorIdAndResolvedAtIsNull(Long monitorId);
}
