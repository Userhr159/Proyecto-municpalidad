package com.carlos.pe.service_auth.dto.Ciudadano;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class CuidadanoResponseDTO {
    private Long id;
    private String nombre;
    private String apellido;
    private String dni;
    private String email;
}