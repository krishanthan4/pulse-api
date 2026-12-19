package com.sprinsec.pulse_api.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.sprinsec.pulse_api.service.AlertService;
import com.sprinsec.pulse_api.store.DeadlineStore;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class OverdueChecker {
    private final DeadlineStore deadlines;
    private final AlertService alertService;
    

    @Scheduled(fixedDelay = 5000)
    public void check(){
        for(String id: deadlines.claimOverdue()){
            // log.warn("Monitor {} is OVERDUE!", id);
            // deadlines.remove(id);
            alertService.handleOverdue(Long.parseLong(id));
        }
    }
}
