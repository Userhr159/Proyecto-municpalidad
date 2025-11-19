package com.carlos.pe.service_auth.service;

import com.carlos.pe.service_auth.dto.*;
import com.carlos.pe.service_auth.model.Usuario;

public interface AuthService {
    UsuarioDTO register(RegisterRequestDTO request);
    UsuarioDTO registerCuidadano(RegisterCuidadanoRequestDTO request); // 👈 este faltaba
    UsuarioDTO registerTrabajador(RegisterTrabajadorRequestDTO request);


    LoginResponseDTO login(LoginRequestDTO request);
    UsuarioDTO obtenerPorUsername(String username);
}