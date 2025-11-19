package edu.cibertec.pe.municipalidad_service.Trabajador.dtos;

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
    private String username;
    private String nombre;
    private String apellido;

    private Long areaId;
    private String areaNombre;
}
