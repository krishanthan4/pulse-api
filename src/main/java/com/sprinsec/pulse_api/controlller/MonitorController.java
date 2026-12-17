package com.sprinsec.pulse_api.controlller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.sprinsec.pulse_api.DTO.CreateMonitorRequest;
import com.sprinsec.pulse_api.DTO.MonitorResponse;
import com.sprinsec.pulse_api.entity.Monitor;
import com.sprinsec.pulse_api.repository.MonitorRepository;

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



@RestController
public class MonitorController {
    
    private final MonitorRepository repo;

    public MonitorController(MonitorRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/api/monitors")
    @ResponseStatus(HttpStatus.CREATED)
    public MonitorResponse create(@Valid @RequestBody CreateMonitorRequest req) {
        var monitor = new Monitor(req.name(),req.interval_seconds(),req.grace_seconds(),req.webhook_url());
        return MonitorResponse.from(repo.save(monitor));
    }
    
    @PostMapping("/ping/{token}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Transactional
    public void ping(@PathVariable UUID token) {
        var monitor = repo.findByPingToken(token).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
                monitor.ping();        
    }
    
    @GetMapping("/api/monitors/{id}")
    public MonitorResponse getMethodName(@PathVariable Long id) {
     return repo.findById(id).map(MonitorResponse::from).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
    
}
