package com.sprinsec.pulse_api.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sprinsec.pulse_api.entity.Monitor;

public interface MonitorRepository extends JpaRepository<Monitor, Long> {
    Optional<Monitor> findByPingToken(UUID pingToken);
}
