package edu.cibertec.pe.municipalidad_service.Area.service;

import edu.cibertec.pe.municipalidad_service.Area.dto.AreaRequestDTO;
import edu.cibertec.pe.municipalidad_service.Area.dto.AreaResponseDTO;

import java.util.List;

public interface AreaService {

    AreaResponseDTO registrar(AreaRequestDTO request);

    List<AreaResponseDTO> listar();

    AreaResponseDTO obtenerPorId(Long id);

    AreaResponseDTO actualizar(Long id, AreaRequestDTO request);

    void eliminar(Long id);
}
