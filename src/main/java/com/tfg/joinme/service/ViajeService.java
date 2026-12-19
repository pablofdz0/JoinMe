package com.tfg.joinme.service;

import com.tfg.joinme.dto.ViajeForm;
import com.tfg.joinme.model.Usuario;
import com.tfg.joinme.model.Viaje;
import com.tfg.joinme.repository.UsuarioRepository;
import com.tfg.joinme.repository.ViajeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ViajeService {
    private final UsuarioRepository usuarioRepository;
    private final ViajeRepository viajeRepository;

    public ViajeService (UsuarioRepository usuarioRepository, ViajeRepository viajeRepository){
        this.usuarioRepository = usuarioRepository;
        this.viajeRepository = viajeRepository;
    }

    public List<Viaje> misViajes(String email){
        Usuario usuario = buscarUsuario(email);
        return viajeRepository.findByPropietario(usuario);
    }

    public void crear(ViajeForm form, String email){
        Usuario usuario = buscarUsuario(email);
        Viaje viaje = new Viaje(form.getNombre(), form.getDestino(),
                form.getFechaInicio(), form.getFechaFin(), usuario);
        viajeRepository.save(viaje);

    }

    public Usuario buscarUsuario(String email){
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalStateException("Usuario no encontrado"));
    }

}
