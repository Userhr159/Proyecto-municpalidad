package edu.cibertec.pe.municipalidad_service.Trabajador.controller;

import edu.cibertec.pe.municipalidad_service.Trabajador.dtos.TrabajadorRequestDTO;
import edu.cibertec.pe.municipalidad_service.Trabajador.dtos.TrabajadorResponseDTO;
import edu.cibertec.pe.municipalidad_service.Trabajador.service.TrabajadorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trabajador")
@RequiredArgsConstructor
public class TrabajadorController {

    private final TrabajadorService trabajadorService;

    // ---------------------------------------------------------
    // REGISTRAR TRABAJADOR DESDE AUTH-SERVICE
    // ---------------------------------------------------------
    @PostMapping("/register")
    public ResponseEntity<TrabajadorResponseDTO> registrarTrabajador(
            @RequestHeader("X-User-Name") String username,
            @RequestBody TrabajadorRequestDTO request
    ) {
        TrabajadorResponseDTO trabajador = trabajadorService.registrarTrabajador(username, request);
        return ResponseEntity.ok(trabajador);
    }

    // ---------------------------------------------------------
    // OBTENER TRABAJADOR POR USERNAME
    // ---------------------------------------------------------
    @GetMapping("/username/{username}")
    public ResponseEntity<TrabajadorResponseDTO> obtenerPorUsername(
            @PathVariable String username
    ) {
        return ResponseEntity.ok(trabajadorService.obtenerPorUsername(username));
    }

    // ---------------------------------------------------------
    // LISTAR TODOS LOS TRABAJADORES
    // ---------------------------------------------------------
    @GetMapping
    public ResponseEntity<List<TrabajadorResponseDTO>> listar() {
        return ResponseEntity.ok(trabajadorService.listar());
    }

    // ---------------------------------------------------------
    // OBTENER TRABAJADOR POR ID
    // ---------------------------------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<TrabajadorResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(trabajadorService.obtenerPorId(id));
    }

    // ---------------------------------------------------------
    // ACTUALIZAR TRABAJADOR
    // ---------------------------------------------------------
    @PutMapping("/{id}")
    public ResponseEntity<TrabajadorResponseDTO> actualizar(
            @PathVariable Long id,
            @RequestBody TrabajadorRequestDTO request
    ) {
        return ResponseEntity.ok(trabajadorService.actualizar(id, request));
    }

    // ---------------------------------------------------------
    // ELIMINAR TRABAJADOR
    // ---------------------------------------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        trabajadorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}