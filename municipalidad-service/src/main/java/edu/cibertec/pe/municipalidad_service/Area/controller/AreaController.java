package edu.cibertec.pe.municipalidad_service.Area.controller;

import edu.cibertec.pe.municipalidad_service.Area.dto.AreaRequestDTO;
import edu.cibertec.pe.municipalidad_service.Area.dto.AreaResponseDTO;
import edu.cibertec.pe.municipalidad_service.Area.service.AreaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/areas")
@RequiredArgsConstructor
public class AreaController {

    private final AreaService areaService;

    @PostMapping
    public ResponseEntity<AreaResponseDTO> registrar(@RequestBody AreaRequestDTO request) {
        return ResponseEntity.ok(areaService.registrar(request));
    }

    @GetMapping
    public ResponseEntity<List<AreaResponseDTO>> listar() {
        return ResponseEntity.ok(areaService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AreaResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(areaService.obtenerPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AreaResponseDTO> actualizar(
            @PathVariable Long id,
            @RequestBody AreaRequestDTO request
    ) {
        return ResponseEntity.ok(areaService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        areaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
