package com.smidev.appclientes.services.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.smidev.appclientes.dto.EventHubMessageRequestDTO;
import com.smidev.appclientes.services.EventHubService;
import com.azure.messaging.eventhubs.EventData;
import com.azure.messaging.eventhubs.EventHubProducerAsyncClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.util.Collections;

@Service
@Slf4j
@RequiredArgsConstructor
public class EventHubServiceImpl implements EventHubService {

    private final EventHubProducerAsyncClient producer;
    private final ObjectMapper objectMapper;

    @Override
    @Async("eventHubExecutor")
    public void sendMessage(EventHubMessageRequestDTO message) {
        try {
            String jsonMessage = objectMapper.writeValueAsString(message);
            EventData eventData = new EventData(jsonMessage);
            producer.send(Collections.singletonList(eventData))
                    .doOnSuccess(unused -> log.info("Mensaje enviado al Event Hub: {}", jsonMessage))
                    .doOnError(err -> log.error("Error al enviar mensaje al Event Hub", err))
                    .subscribe();
        } catch (Exception e) {
            log.error("Excepción en envío de Event Hub", e);
        }
    }
}
