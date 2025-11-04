package com.smidev.appclientes.services.impl;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.smidev.appclientes.dto.ClienteRequestDTO;
import com.smidev.appclientes.dto.ClienteResponseDTO;
import com.smidev.appclientes.dto.EventHubMessageRequestDTO;
import com.smidev.appclientes.enums.ClienteEstado;
import com.smidev.appclientes.mapper.ClienteMapper;
import com.smidev.appclientes.persistence.entities.Cliente;
import com.smidev.appclientes.persistence.repositories.ClienteRepository;
import com.smidev.appclientes.services.ClienteService;
import com.smidev.appclientes.services.EventHubService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;
import java.util.stream.StreamSupport;

@Service
@Slf4j
public class ClienteServiceImpl implements ClienteService {
    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;
    private final EventHubService eventHubService;
    private final ObjectMapper  objectMapper;
    public ClienteServiceImpl(ClienteRepository clienteRepository, ClienteMapper clienteMapper, EventHubService eventHubService, ObjectMapper objectMapper) {
        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
        this.eventHubService=eventHubService;
        this.objectMapper= objectMapper;
    }

    @Override
    public ClienteResponseDTO create(ClienteRequestDTO clienteRequestDTO) {
        clienteRequestDTO.setId(this.generateId());
        clienteRequestDTO.setEstado(ClienteEstado.ACTIVO);
        clienteRequestDTO.setFechaCreacion(LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS));
        Cliente cliente = clienteMapper.toEntity(clienteRequestDTO);
        Cliente nuevoCliente= clienteRepository.save(cliente);
        //eventhub
        try {
            // Construcción del mensaje a enviar al EventHub
            EventHubMessageRequestDTO message = EventHubMessageRequestDTO.builder()
                    .analyticsTraceSource("application-SMP")
                    .applicationId("SMP")
                    .channelOperationNumber(String.valueOf(System.currentTimeMillis()))
                    .consumerId("SMP")
                    .currentDate(LocalDateTime.now().toString())
                    .customerId(nuevoCliente.getId())
                    .region("US-EAST-2")
                    .statusCode("0000")
                    .timestamp(System.currentTimeMillis())
                    .traceId(UUID.randomUUID().toString())
                    .inbound(objectMapper.writeValueAsString(clienteRequestDTO))
                    .outbound(objectMapper.writeValueAsString(nuevoCliente))
                    .transactionCode("102")
                    .build();

            // Envío asíncrono al Event Hub
            eventHubService.sendMessage(message);

        } catch (JsonProcessingException e) {
            log.error("Error serializando objeto JSON para EventHub", e);
        }

        return clienteMapper.toDto(nuevoCliente);
    }

    @Override
    public List<ClienteResponseDTO> getAll() {
        Iterable<Cliente> clienteIterable= clienteRepository.findAll();
        return StreamSupport.stream(clienteIterable.spliterator(), false).map(clienteMapper::toDto).toList();
    }

    private String generateId() {
        return UUID.randomUUID().toString();
    }
}
