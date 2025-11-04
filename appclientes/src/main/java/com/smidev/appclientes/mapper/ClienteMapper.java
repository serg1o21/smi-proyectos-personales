package com.smidev.appclientes.mapper;


import com.smidev.appclientes.dto.ClienteRequestDTO;
import com.smidev.appclientes.dto.ClienteResponseDTO;
import com.smidev.appclientes.persistence.entities.Cliente;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ClienteMapper {
    @Mapping(target = "nombreCompleto", expression = "java(cliente.getNombre() + \" \" + cliente.getApellidoPaterno() + \" \" + cliente.getApellidoMaterno())")
    public ClienteResponseDTO toDto(Cliente cliente);
    public Cliente toEntity(ClienteRequestDTO clienteRequestDTO);
    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(ClienteRequestDTO clienteRequestDTO, @MappingTarget Cliente cliente);

}
