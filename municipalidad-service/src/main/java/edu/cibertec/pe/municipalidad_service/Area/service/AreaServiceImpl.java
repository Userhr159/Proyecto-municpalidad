package edu.cibertec.pe.municipalidad_service.Area.service;

import edu.cibertec.pe.municipalidad_service.Area.dto.AreaRequestDTO;
import edu.cibertec.pe.municipalidad_service.Area.dto.AreaResponseDTO;
import edu.cibertec.pe.municipalidad_service.Area.entity.Area;
import edu.cibertec.pe.municipalidad_service.Area.repository.AreaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AreaServiceImpl implements AreaService {

    private final AreaRepository areaRepository;

    @Override
    public AreaResponseDTO registrar(AreaRequestDTO request) {

        if (areaRepository.existsByNombreArea(request.getNombreArea())) {
            throw new RuntimeException("El nombre del área ya existe");
        }

        Area area = Area.builder()
                .nombreArea(request.getNombreArea())
                .build();

        Area guardado = areaRepository.save(area);

        return toDTO(guardado);
    }

    @Override
    public List<AreaResponseDTO> listar() {
        return areaRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public AreaResponseDTO obtenerPorId(Long id) {
        Area area = areaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Área no encontrada"));
        return toDTO(area);
    }

    @Override
    public AreaResponseDTO actualizar(Long id, AreaRequestDTO request) {

        Area area = areaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Área no encontrada"));

        area.setNombreArea(request.getNombreArea());

        Area actualizado = areaRepository.save(area);

        return toDTO(actualizado);
    }

    @Override
    public void eliminar(Long id) {
        if (!areaRepository.existsById(id)) {
            throw new RuntimeException("Área no encontrada");
        }
        areaRepository.deleteById(id);
    }

    private AreaResponseDTO toDTO(Area area) {
        return AreaResponseDTO.builder()
                .id(area.getId())
                .nombreArea(area.getNombreArea())
                .build();
    }
}
