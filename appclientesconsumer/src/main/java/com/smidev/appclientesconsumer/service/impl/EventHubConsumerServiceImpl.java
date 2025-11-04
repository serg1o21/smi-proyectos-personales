package com.smidev.appclientesconsumer.service.impl;

import com.azure.messaging.eventhubs.models.EventContext;
import com.azure.messaging.eventhubs.models.ErrorContext;
import com.smidev.appclientesconsumer.repository.BlobRepository;
import com.smidev.appclientesconsumer.service.EventHubConsumerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EventHubConsumerServiceImpl implements EventHubConsumerService {

    private final BlobRepository blobRepository;

    @Override
    public void processEvent(EventContext eventContext) {
        try {
            String body = new String(eventContext.getEventData().getBody());

            //log del evento recibido
            log.info("Evento recibido desde Event Hub: {}", body);

            //subida asincrona al blob storage
            blobRepository.saveEventAsync(body)
                    .thenRun(() -> {
                        log.info("Evento guardado exitosamente en Blob Storage y checkpoint actualizado");
                        eventContext.updateCheckpoint();
                    })
                    .exceptionally(ex -> {
                        log.error("Error al subir evento al Blob Storage: {}", ex.getMessage(), ex);
                        return null;
                    });

        } catch (Exception ex) {
            log.error("Error procesando evento: {}", ex.getMessage(), ex);
        }
    }

    @Override
    public void processError(ErrorContext errorContext) {
        log.error("Error en el EventProcessorClient: {}",
                errorContext.getThrowable().getMessage(),
                errorContext.getThrowable());
    }
}
