package com.sprinsec.pulse_api.entity;

import java.time.Instant;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
public class Incident {
@Id @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
private Long id;
private Long monitorId;
private Instant openedAt;
private Instant resolvedAt;
    
public Incident(Long monitorId) {
    this.monitorId = monitorId;
    this.openedAt = Instant.now();
}
public void resolve() {
    this.resolvedAt = Instant.now();
}

}