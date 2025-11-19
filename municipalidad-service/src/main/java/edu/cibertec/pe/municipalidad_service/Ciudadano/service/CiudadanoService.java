package edu.cibertec.pe.municipalidad_service.Ciudadano.service;

import edu.cibertec.pe.municipalidad_service.Ciudadano.dto.CiudadanoDTO;
import edu.cibertec.pe.municipalidad_service.Ciudadano.dto.CiudadanoRequestDTO;
import edu.cibertec.pe.municipalidad_service.Ciudadano.dto.CiudadanoResponseDTO;

import java.util.List;

public interface CiudadanoService {
    CiudadanoResponseDTO crearCiudadano(String username, CiudadanoRequestDTO dto);
    CiudadanoDTO obtenerPorUsername(String username);
    List<CiudadanoDTO> listarCiudadano();
}