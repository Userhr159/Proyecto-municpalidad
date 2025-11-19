package edu.cibertec.pe.municipalidad_service.Trabajador.service;

import edu.cibertec.pe.municipalidad_service.Trabajador.dtos.TrabajadorRequestDTO;
import edu.cibertec.pe.municipalidad_service.Trabajador.dtos.TrabajadorResponseDTO;

import java.util.List;

public interface TrabajadorService {

    TrabajadorResponseDTO registrarTrabajador(String username, TrabajadorRequestDTO request);

    TrabajadorResponseDTO obtenerPorUsername(String username);

    List<TrabajadorResponseDTO> listar();

    TrabajadorResponseDTO obtenerPorId(Long id);

    TrabajadorResponseDTO actualizar(Long id, TrabajadorRequestDTO request);

    void eliminar(Long id);
}
