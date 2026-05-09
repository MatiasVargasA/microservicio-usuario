package com.donaton.usuario.service.impl;

import com.donaton.usuario.dto.UsuarioRequestDTO;
import com.donaton.usuario.dto.UsuarioResponseDTO;
import com.donaton.usuario.model.Usuario;
import com.donaton.usuario.repository.UsuarioRepository;
import com.donaton.usuario.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository repository;

    @Override
    public UsuarioResponseDTO crearUsuario(UsuarioRequestDTO dto) {

        Usuario usuario = Usuario.builder()
                .nombre(dto.getNombre())
                .correo(dto.getCorreo())
                .password(dto.getPassword())
                .rol(dto.getRol())
                .build();

        Usuario guardado = repository.save(usuario);

        return UsuarioResponseDTO.builder()
                .id(guardado.getId())
                .nombre(guardado.getNombre())
                .correo(guardado.getCorreo())
                .rol(guardado.getRol())
                .build();
    }

    @Override
    public List<UsuarioResponseDTO> listarUsuarios() {

        return repository.findAll()
                .stream()
                .map(usuario -> UsuarioResponseDTO.builder()
                        .id(usuario.getId())
                        .nombre(usuario.getNombre())
                        .correo(usuario.getCorreo())
                        .rol(usuario.getRol())
                        .build())
                .toList();
    }
}