package com.carlos.pe.service_auth.dto.Trabajador;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrabajadorRequestDTO {
    private String nombre;
    private String apellido;
    private Long areaId;
}
