package com.smidev.appclientes.services;

import com.smidev.appclientes.dto.EventHubMessageRequestDTO;

public interface EventHubService {
    public void sendMessage(EventHubMessageRequestDTO eventHubMessageRequestDTO);

}
