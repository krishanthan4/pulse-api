package com.sprinsec.pulse_api.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import com.sprinsec.pulse_api.entity.Incident;
import com.sprinsec.pulse_api.entity.Monitor;
import com.sprinsec.pulse_api.repository.IncidentRepository;
import com.sprinsec.pulse_api.repository.MonitorRepository;
import com.sprinsec.pulse_api.util.WebhookSender;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AlertService {
    private final MonitorRepository monitors; 
    private final IncidentRepository incidents;
    private final WebhookSender webhooks;
    private final TransactionTemplate tx;

    @Transactional
    public void handleOverdue(Long monitorId){
        // 1. DB work, commited when this block ends
        Monitor monitor = tx.execute(status ->
            monitors.findById(monitorId).map(m ->{
                m.markDown();
                incidents.save(new Incident(m.getId()));
                return m;
            }).orElse(null));

        // 2. Slow network call, outside the transaction
            if(monitor != null){
                webhooks.send(monitor);
            }
    }
}
