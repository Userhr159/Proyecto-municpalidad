package edu.cibertec.pe.municipalidad_service.Area.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AreaResponseDTO {
    private Long id;
    private String nombreArea;
}
