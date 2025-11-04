package com.smidev.appclientesconsumer.service;

import com.azure.messaging.eventhubs.models.EventContext;
import com.azure.messaging.eventhubs.models.ErrorContext;

public interface EventHubConsumerService {

    void processEvent(EventContext eventContext);

    void processError(ErrorContext errorContext);
}
