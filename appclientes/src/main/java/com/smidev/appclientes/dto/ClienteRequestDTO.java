package com.smidev.appclientes.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.smidev.appclientes.enums.ClienteEstado;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

import static com.smidev.appclientes.constants.ValidationMessage.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClienteRequestDTO {
    private String id;
    @NotEmpty(message = NOMBRE_NO_VACIO_NO_NULO)
    private String nombre;
    @NotEmpty(message = APELLIDO_PATERNO_NO_VACIO_NO_NULO)
    private String apellidoPaterno;
    @NotNull(message = APELLIDO_MATERNO_NO_NULO)
    private String apellidoMaterno;
    private ClienteEstado estado;
    private LocalDateTime fechaCreacion;
}
