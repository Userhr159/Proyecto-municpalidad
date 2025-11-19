package edu.cibertec.pe.municipalidad_service.Ciudadano.controller;

import edu.cibertec.pe.municipalidad_service.Ciudadano.dto.CiudadanoDTO;
import edu.cibertec.pe.municipalidad_service.Ciudadano.dto.CiudadanoRequestDTO;
import edu.cibertec.pe.municipalidad_service.Ciudadano.dto.CiudadanoResponseDTO;
import edu.cibertec.pe.municipalidad_service.Ciudadano.service.CiudadanoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ciudadano")
@RequiredArgsConstructor
public class CuidadanoController {

    private final CiudadanoService cuidadanoService;
    @PostMapping("/register")
    public ResponseEntity<CiudadanoResponseDTO> crearCiudadano(
            @RequestHeader("X-User-Name") String username,
            @RequestBody CiudadanoRequestDTO dto) {
        return ResponseEntity.ok(cuidadanoService.crearCiudadano(username, dto));
    }

    @GetMapping("/{username}")
    public ResponseEntity<CiudadanoDTO> obtenerCliente(@PathVariable String username) {
        return ResponseEntity.ok(cuidadanoService.obtenerPorUsername(username));
    }

    @GetMapping
    public ResponseEntity<List<CiudadanoDTO>> listarClientes() {
        return ResponseEntity.ok(cuidadanoService.listarCiudadano());
    }
}