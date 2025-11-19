package edu.cibertec.pe.municipalidad_service.Trabajador.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrabajadorRequestDTO {
    private String nombre;
    private String apellido;
    private Long areaId;
}
