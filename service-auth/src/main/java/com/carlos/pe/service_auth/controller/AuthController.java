package com.carlos.pe.service_auth.controller;

import com.carlos.pe.service_auth.dto.*;
import com.carlos.pe.service_auth.model.Usuario;
import com.carlos.pe.service_auth.service.AuthService;
import com.carlos.pe.service_auth.service.UsuarioServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // ---------------------------------------------------------
    // REGISTRO GENERAL (ADMIN CREA USUARIO DE CUALQUIER ROL)
    // ---------------------------------------------------------
    @PostMapping("/register")
    public ResponseEntity<UsuarioDTO> register(@Valid @RequestBody RegisterRequestDTO request) {
        UsuarioDTO usuario = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuario);
    }

    // ---------------------------------------------------------
    // REGISTRO DE CIUDADANO
    // ---------------------------------------------------------
    @PostMapping("/register-ciudadano")
    public ResponseEntity<UsuarioDTO> registerCiudadano(
            @Valid @RequestBody RegisterCuidadanoRequestDTO request) {

        UsuarioDTO usuario = authService.registerCuidadano(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuario);
    }

    // ---------------------------------------------------------
    // REGISTRO DE TRABAJADOR
    // ---------------------------------------------------------
    @PostMapping("/register-trabajador")
    public ResponseEntity<UsuarioDTO> registerTrabajador(
            @Valid @RequestBody RegisterTrabajadorRequestDTO request) {

        UsuarioDTO usuario = authService.registerTrabajador(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuario);
    }

    // ---------------------------------------------------------
    // LOGIN
    // ---------------------------------------------------------
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) {
        LoginResponseDTO response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    // ---------------------------------------------------------
    // OBTENER USUARIO POR USERNAME
    // ---------------------------------------------------------
    @GetMapping("/usuario/{username}")
    public ResponseEntity<UsuarioDTO> obtenerUsuario(@PathVariable String username) {
        UsuarioDTO usuario = authService.obtenerPorUsername(username);
        return ResponseEntity.ok(usuario);
    }
}
