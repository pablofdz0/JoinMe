package com.tfg.joinme.service;

import com.tfg.joinme.dto.RegistroForm;
import com.tfg.joinme.model.Usuario;
import com.tfg.joinme.repository.UsuarioRepository;
import jakarta.websocket.server.ServerEndpoint;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder){
        this.passwordEncoder = passwordEncoder;
        this.usuarioRepository = usuarioRepository;
    }

    public boolean existeEmail(String email){
        return usuarioRepository.existsByEmail(normalizar(email));
    }

    public String normalizar(String cadena){
        return cadena.trim().toLowerCase();
    }

    public void registrar(RegistroForm form){
        String hash = passwordEncoder.encode(form.getPassword());
        Usuario usuario = new Usuario(normalizar(form.getEmail()), form.getNombre(), hash);
        usuarioRepository.save(usuario);
    }


}
