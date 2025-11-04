package com.smidev.appclientes.config;

import com.azure.messaging.eventhubs.EventHubClientBuilder;
import com.azure.messaging.eventhubs.EventHubProducerAsyncClient;
import com.azure.messaging.eventhubs.EventHubProducerClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class EventHubConfig {

    @Value("${azure.eventhub.connection-string}")
    private String connectionString;

    @Value("${azure.eventhub.name}")
    private String eventHubName;

    @Bean
    public EventHubProducerAsyncClient eventHubProducerAsyncClient() {
        return new EventHubClientBuilder()
                .connectionString(connectionString, eventHubName)
                .buildAsyncProducerClient();
    }
}
