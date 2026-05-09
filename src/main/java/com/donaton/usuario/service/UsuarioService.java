package com.donaton.usuario.service;

import com.donaton.usuario.dto.UsuarioRequestDTO;
import com.donaton.usuario.dto.UsuarioResponseDTO;

import java.util.List;

public interface UsuarioService {

    UsuarioResponseDTO crearUsuario(UsuarioRequestDTO dto);

    List<UsuarioResponseDTO> listarUsuarios();
}