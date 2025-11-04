package com.smidev.appclientes.controllers;

import com.smidev.appclientes.dto.ClienteRequestDTO;
import com.smidev.appclientes.dto.ClienteResponseDTO;
import com.smidev.appclientes.services.ClienteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public ResponseEntity<ClienteResponseDTO> createCliente(@Valid @RequestBody ClienteRequestDTO clienteRequestDTO,@RequestHeader(value = "consumerId") String consumerId,@RequestHeader(value = "traceparent") String traceparent, @RequestHeader(value = "deviceType") String deviceType, @RequestHeader(value = "deviceId") String deviceId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.clienteService.create(clienteRequestDTO));
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponseDTO>> listClientes() {
        return ResponseEntity.ok(this.clienteService.getAll());
    }
}
