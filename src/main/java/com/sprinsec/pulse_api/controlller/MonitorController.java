package com.sprinsec.pulse_api.controlller;

import com.sprinsec.pulse_api.repository.IncidentRepository;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.sprinsec.pulse_api.dto.CreateMonitorRequest;
import com.sprinsec.pulse_api.dto.MonitorResponse;
import com.sprinsec.pulse_api.entity.Incident;
import com.sprinsec.pulse_api.entity.Monitor;
import com.sprinsec.pulse_api.entity.MonitorStatus;
import com.sprinsec.pulse_api.repository.MonitorRepository;
import com.sprinsec.pulse_api.store.DeadlineStore;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.time.Instant;
import java.util.UUID;

import org.springframework.http.HttpStatus;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Tag(name ="Monitors")
@RestController
public class MonitorController {
    
    private final IncidentRepository incidents;
    private final MonitorRepository repo;
    private final DeadlineStore deadlines;

    public MonitorController(MonitorRepository repo, DeadlineStore deadlines, IncidentRepository incidents) {
        this.repo = repo;
        this.deadlines = deadlines;
        this.incidents = incidents;
    }

    @Operation(summary = "create a monitor")
    @PostMapping("/api/monitors")
    @ResponseStatus(HttpStatus.CREATED)
    public MonitorResponse create(@Valid @RequestBody CreateMonitorRequest req) {
        var monitor = new Monitor(req.name(),req.intervalSeconds(),req.graceSeconds(),req.webhookUrl());
        return MonitorResponse.from(repo.save(monitor));
    }
    
    @Operation(summary = "Heartbeat ping from a job",
           description = "Resets the deadline. Resolves any open incident.")
    @PostMapping("/ping/{token}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Transactional
    public void ping(@PathVariable UUID token) {
        var monitor = repo.findByPingToken(token).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        if(monitor.getStatus() == MonitorStatus.DOWN){
            incidents.findByMonitorIdAndResolvedAtIsNull(monitor.getId())
            .ifPresent(Incident::resolve);
        }
                monitor.ping();    
                
   var deadline = Instant.now()
        .plusSeconds(monitor.getIntervalSeconds() + monitor.getGraceSeconds());
deadlines.schedule(monitor.getId(), deadline);
    }
    
    @GetMapping("/api/monitors/{id}")
    public MonitorResponse getMonitor(@PathVariable Long id) {
     return repo.findById(id).map(MonitorResponse::from).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
    
}
