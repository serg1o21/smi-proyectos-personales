package com.smidev.appclientesconsumer.config;

import com.azure.messaging.eventhubs.EventProcessorClient;
import com.azure.messaging.eventhubs.EventProcessorClientBuilder;
import com.azure.messaging.eventhubs.checkpointstore.blob.BlobCheckpointStore;
import com.azure.storage.blob.BlobContainerAsyncClient;
import com.azure.storage.blob.BlobContainerClientBuilder;
import com.azure.storage.blob.BlobContainerClient;
import com.smidev.appclientesconsumer.service.EventHubConsumerService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EventHubConsumerConfig {

    @Value("${azure.eventhub.connection-string}")
    private String eventHubConnectionString;

    @Value("${azure.eventhub.name}")
    private String eventHubName;

    @Value("${azure.storage.connection-string}")
    private String storageConnectionString;

    @Value("${azure.storage.container-name}")
    private String containerName;

    @Bean
    public BlobContainerClient blobContainerClient() {
        return new BlobContainerClientBuilder()
                .connectionString(storageConnectionString)
                .containerName(containerName)
                .buildClient();
    }

    @Bean
    public BlobContainerAsyncClient blobContainerAsyncClient() {
        return new BlobContainerClientBuilder()
                .connectionString(storageConnectionString)
                .containerName(containerName)
                .buildAsyncClient();
    }

    @Bean
    public EventProcessorClient eventProcessorClient(BlobContainerAsyncClient blobContainerAsyncClient,
                                                     EventHubConsumerService consumerService) {
        EventProcessorClient processorClient = new EventProcessorClientBuilder()
                .consumerGroup("$Default")
                .connectionString(eventHubConnectionString, eventHubName)
                .processEvent(consumerService::processEvent)
                .processError(consumerService::processError)
                .checkpointStore(new BlobCheckpointStore(blobContainerAsyncClient))
                .buildEventProcessorClient();

        processorClient.start();
        return processorClient;
    }
}
