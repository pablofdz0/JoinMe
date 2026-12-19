package com.tfg.joinme.repository;

import com.tfg.joinme.model.Usuario;
import com.tfg.joinme.model.Viaje;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ViajeRepository extends JpaRepository<Viaje, Long> {
    List<Viaje> findByPropietario(Usuario propietario);
}
