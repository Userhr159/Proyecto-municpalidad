package edu.cibertec.pe.municipalidad_service.Ciudadano.service;

import edu.cibertec.pe.municipalidad_service.Ciudadano.dto.CiudadanoDTO;
import edu.cibertec.pe.municipalidad_service.Ciudadano.dto.CiudadanoRequestDTO;
import edu.cibertec.pe.municipalidad_service.Ciudadano.dto.CiudadanoResponseDTO;
import edu.cibertec.pe.municipalidad_service.Ciudadano.entity.Ciudadano;
import edu.cibertec.pe.municipalidad_service.Ciudadano.repository.CiudadanoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CiudadanoServiceImpl implements CiudadanoService {

    private final CiudadanoRepository ciudadanoRepository;

    @Override
    public CiudadanoResponseDTO crearCiudadano(String username, CiudadanoRequestDTO dto) {

        if (ciudadanoRepository.findByUsername(username).isPresent()) {
            throw new RuntimeException("El ciudadano ya está registrado");
        }

        Ciudadano ciudadano = Ciudadano.builder()
                .username(username)
                .nombre(dto.getNombre())
                .apellido(dto.getApellido())
                .dni(dto.getDni())
                .email(dto.getEmail())
                .telefono(dto.getTelefono())
                .direccion(dto.getDireccion())
                .fechaRegistro(LocalDateTime.now())
                .build();

        ciudadanoRepository.save(ciudadano);

        return CiudadanoResponseDTO.builder()
                .id(ciudadano.getId())
                .username(username)
                .mensaje("Ciudadano registrado correctamente")
                .build();
    }

    @Override
    public CiudadanoDTO obtenerPorUsername(String username) {
        Ciudadano ciudadano = ciudadanoRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Ciudadano no encontrado"));
        return mapToDTO(ciudadano);
    }

    @Override
    public List<CiudadanoDTO> listarCiudadano() {
        return ciudadanoRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private CiudadanoDTO mapToDTO(Ciudadano ciudadano) {
        return CiudadanoDTO.builder()
                .id(ciudadano.getId())
                .username(ciudadano.getUsername())
                .nombre(ciudadano.getNombre())
                .apellido(ciudadano.getApellido())
                .dni(ciudadano.getDni())
                .email(ciudadano.getEmail())
                .telefono(ciudadano.getTelefono())
                .direccion(ciudadano.getDireccion())
                .fechaRegistro(ciudadano.getFechaRegistro())
                .build();
    }
}
