package com.sprinsec.pulse_api.entity;

import java.time.Instant;
import java.util.Date;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Monitor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private UUID pingToken;
    private int intervalSeconds;
    private int graceSeconds;
    private String webhookUrl;
    @Enumerated(EnumType.STRING)
    private MonitorStatus status;
    private Instant lastPingAt;
    private Instant createdAt;
    
    public Monitor(String name, int intervalSeconds, int graceSeconds, String webhookUrl) {
        this.name = name;
        this.intervalSeconds = intervalSeconds;
        this.graceSeconds = graceSeconds;
        this.webhookUrl = webhookUrl;
        this.pingToken = UUID.randomUUID();
        this.status = MonitorStatus.NEW;
        this.createdAt = Instant.now();
    }

    public void ping(){
        this.lastPingAt = Instant.now();
        this.status = MonitorStatus.UP;
    }

    public void markDown(){
        this.status = MonitorStatus.DOWN;
    }
}
