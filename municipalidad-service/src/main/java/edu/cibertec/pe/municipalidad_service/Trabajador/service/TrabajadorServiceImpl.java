package edu.cibertec.pe.municipalidad_service.Trabajador.service;

import edu.cibertec.pe.municipalidad_service.Area.entity.Area;
import edu.cibertec.pe.municipalidad_service.Area.repository.AreaRepository;
import edu.cibertec.pe.municipalidad_service.Trabajador.dtos.TrabajadorRequestDTO;
import edu.cibertec.pe.municipalidad_service.Trabajador.dtos.TrabajadorResponseDTO;
import edu.cibertec.pe.municipalidad_service.Trabajador.entity.Trabajador;
import edu.cibertec.pe.municipalidad_service.Trabajador.repository.TrabajadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TrabajadorServiceImpl implements TrabajadorService {

    private final TrabajadorRepository trabajadorRepository;
    private final AreaRepository areaRepository;

    @Override
    public TrabajadorResponseDTO registrarTrabajador(String username, TrabajadorRequestDTO request) {

        Area area = areaRepository.findById(request.getAreaId())
                .orElseThrow(() -> new RuntimeException("Área no encontrada"));

        Trabajador trabajador = Trabajador.builder()
                .username(username)
                .nombre(request.getNombre())
                .apellido(request.getApellido())
                .area(area)
                .build();

        Trabajador guardado = trabajadorRepository.save(trabajador);

        return toDTO(guardado);
    }

    @Override
    public TrabajadorResponseDTO obtenerPorUsername(String username) {
        Trabajador trabajador = trabajadorRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Trabajador no encontrado"));
        return toDTO(trabajador);
    }

    @Override
    public List<TrabajadorResponseDTO> listar() {
        return trabajadorRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public TrabajadorResponseDTO obtenerPorId(Long id) {
        Trabajador trabajador = trabajadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trabajador no encontrado"));
        return toDTO(trabajador);
    }

    @Override
    public TrabajadorResponseDTO actualizar(Long id, TrabajadorRequestDTO request) {

        Trabajador trabajador = trabajadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trabajador no encontrado"));

        Area area = areaRepository.findById(request.getAreaId())
                .orElseThrow(() -> new RuntimeException("Área no encontrada"));

        trabajador.setNombre(request.getNombre());
        trabajador.setApellido(request.getApellido());
        trabajador.setArea(area);

        Trabajador actualizado = trabajadorRepository.save(trabajador);

        return toDTO(actualizado);
    }

    @Override
    public void eliminar(Long id) {
        trabajadorRepository.deleteById(id);
    }

    // -----------------------------
    // HELPER MAPPER
    // -----------------------------
    private TrabajadorResponseDTO toDTO(Trabajador t) {
        return TrabajadorResponseDTO.builder()
                .id(t.getId())
                .username(t.getUsername())
                .nombre(t.getNombre())
                .apellido(t.getApellido())
                .areaId(t.getArea().getId())
                .areaNombre(t.getArea().getNombreArea())
                .build();
    }
}
