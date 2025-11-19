package com.carlos.pe.service_auth.dto;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterTrabajadorRequestDTO {
    private String username;
    private String password;
    private String nombre;
    private String apellido;
    private Long areaId;
}
