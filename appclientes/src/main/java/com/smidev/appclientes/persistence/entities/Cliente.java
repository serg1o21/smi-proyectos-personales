package com.smidev.appclientes.persistence.entities;

import com.azure.spring.data.cosmos.core.mapping.Container;
import com.azure.spring.data.cosmos.core.mapping.PartitionKey;
import com.smidev.appclientes.enums.ClienteEstado;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Container(containerName = "clientes")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {
    @Id
    @PartitionKey
    private String id;
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private ClienteEstado estado;
    private String fechaCreacion;

}
