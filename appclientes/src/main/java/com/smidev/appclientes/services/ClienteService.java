package com.smidev.appclientes.services;


import com.smidev.appclientes.dto.ClienteRequestDTO;
import com.smidev.appclientes.dto.ClienteResponseDTO;

import java.util.List;

public interface ClienteService {

  ClienteResponseDTO create(ClienteRequestDTO clienteRequestDTO);
  List<ClienteResponseDTO> getAll();
}
