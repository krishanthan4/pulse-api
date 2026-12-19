package com.sprinsec.pulse_api.dto;
import java.time.Instant;
import java.util.UUID;

import com.sprinsec.pulse_api.entity.Monitor;
import com.sprinsec.pulse_api.entity.MonitorStatus;

public record MonitorResponse(Long id, String name, UUID pingToken,
                              MonitorStatus status, Instant lastPingAt) {
    public static MonitorResponse from(Monitor m) {
        return new MonitorResponse(m.getId(), m.getName(), m.getPingToken(),
            m.getStatus(), m.getLastPingAt());
    }
}