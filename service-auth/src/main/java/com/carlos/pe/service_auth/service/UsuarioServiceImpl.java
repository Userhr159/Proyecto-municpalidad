package com.carlos.pe.service_auth.service;


import com.carlos.pe.service_auth.dto.*;
import com.carlos.pe.service_auth.dto.Ciudadano.CuidadanoRequestDTO;
import com.carlos.pe.service_auth.dto.Trabajador.TrabajadorRequestDTO;
import com.carlos.pe.service_auth.mapper.UsuarioMapper;
import com.carlos.pe.service_auth.model.Usuario;
import com.carlos.pe.service_auth.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final UsuarioMapper usuarioMapper;
    private final WebClient.Builder webClientBuilder;

    @Value("${urls.service-ciudadano}")
    private String ciudadanoServiceUrl;

    @Value("${urls.service-trabajador}")
    private String trabajadorServiceUrl;

    // ---------------------------------------------------------
    // REGISTRO GENERAL (SOLO USUARIO)
    // ---------------------------------------------------------
    @Override
    public UsuarioDTO register(RegisterRequestDTO request) {
        if (usuarioRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("El nombre de usuario ya está en uso");
        }

        Usuario usuario = Usuario.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .rol(request.getRol())
                .estado(true)
                .build();

        Usuario nuevoUsuario = usuarioRepository.save(usuario);

        return usuarioMapper.toDTO(nuevoUsuario);
    }

    // ---------------------------------------------------------
    // REGISTRO DE CIUDADANO
    // ---------------------------------------------------------
    @Override
    public UsuarioDTO registerCuidadano(RegisterCuidadanoRequestDTO request) {

        if (usuarioRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("El nombre de usuario ya está en uso");
        }

        // Crear usuario
        Usuario usuario = Usuario.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .rol("CUIDADANO")
                .estado(true)
                .build();

        Usuario nuevoUsuario = usuarioRepository.save(usuario);

        // Crear DTO para municipalidad-service
        CuidadanoRequestDTO ciudadanoDto = new CuidadanoRequestDTO(
                request.getNombre(),
                request.getApellido(),
                request.getDni(),
                request.getEmail(),
                request.getTelefono(),
                request.getDireccion()
        );

        try {
            webClientBuilder.build()
                    .post()
                    .uri(ciudadanoServiceUrl + "/register")
                    .header("X-User-Name", request.getUsername())
                    .bodyValue(ciudadanoDto)
                    .retrieve()
                    .bodyToMono(Void.class)
                    .block();

        } catch (Exception e) {
            System.err.println("⚠️ Error al registrar ciudadano en municipalidad-service: " + e.getMessage());
            throw new RuntimeException("Error remoto al registrar ciudadano");
        }

        return usuarioMapper.toDTO(nuevoUsuario);
    }

    // ---------------------------------------------------------
    // REGISTRO DE TRABAJADOR
    // ---------------------------------------------------------
    @Override
    public UsuarioDTO registerTrabajador(RegisterTrabajadorRequestDTO request) {

        if (usuarioRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("El nombre de usuario ya está en uso");
        }

        // Crear usuario
        Usuario usuario = Usuario.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .rol("TRABAJADOR")
                .estado(true)
                .build();

        Usuario nuevoUsuario = usuarioRepository.save(usuario);

        // Crear DTO de trabajador
        TrabajadorRequestDTO trabajadorDto = new TrabajadorRequestDTO(
                request.getNombre(),
                request.getApellido(),
                request.getAreaId()
        );

        try {
            webClientBuilder.build()
                    .post()
                    .uri(trabajadorServiceUrl + "/register")
                    .header("X-User-Name", request.getUsername())
                    .bodyValue(trabajadorDto)
                    .retrieve()
                    .bodyToMono(Void.class)
                    .block();

        } catch (Exception e) {
            System.err.println("⚠️ Error al registrar trabajador en municipalidad-service: " + e.getMessage());
            throw new RuntimeException("Error remoto al registrar trabajador");
        }

        return usuarioMapper.toDTO(nuevoUsuario);
    }

    // ---------------------------------------------------------
    // LOGIN
    // ---------------------------------------------------------
    @Override
    public LoginResponseDTO login(LoginRequestDTO request) {
        Usuario usuario = usuarioRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        String token = jwtService.generateToken(usuario.getUsername(), usuario.getRol());
        return new LoginResponseDTO(token, "Bearer");
    }

    // ---------------------------------------------------------
    // CONSULTAR USUARIO POR USERNAME
    // ---------------------------------------------------------
    @Override
    public UsuarioDTO obtenerPorUsername(String username) {
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        return usuarioMapper.toDTO(usuario);
    }
}

