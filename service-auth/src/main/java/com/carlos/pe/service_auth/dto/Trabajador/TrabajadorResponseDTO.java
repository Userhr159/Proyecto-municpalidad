package com.carlos.pe.service_auth.dto.Trabajador;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrabajadorResponseDTO {

    private Long id;
    private String nombre;
    private String apellido;

    private Long areaId;
    private String areaNombre;
}
