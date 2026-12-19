package com.sprinsec.pulse_api.service;

import java.time.Instant;
import java.util.Map;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.sprinsec.pulse_api.entity.Monitor;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class WebhookSender {
    private final RestClient client = RestClient.create();

    public void send(Monitor m){
        try{
            client.post()
                .uri(m.getWebhookUrl())
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("monitor",m.getName(),
                "status","DOWN",
                "time",Instant.now().toString()
                ))
                .retrieve()
                .toBodilessEntity();
                
            }catch(Exception e){
                log.error("Webhook failed for monitor {}", m.getId(),e);
            }
    }
}
