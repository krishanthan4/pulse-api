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
    private UUID ping_token;
    private int interval_seconds;
    private int grace_seconds;
    private String webhook_url;
    @Enumerated(EnumType.STRING)
    private MonitorStatus status;
    private Instant last_ping_at;
    private Instant created_at;
    
    public Monitor(String name,int interval_seconds,int grace_seconds,String webhook_url) {
        this.name = name;
        this.interval_seconds = interval_seconds;
        this.grace_seconds = grace_seconds;
        this.webhook_url = webhook_url;
        this.ping_token = UUID.randomUUID();
        this.status = MonitorStatus.NEW;
        this.created_at = Instant.now();
    }

    public void ping(){
        this.last_ping_at = Instant.now();
        this.status = MonitorStatus.UP;
    }
}
