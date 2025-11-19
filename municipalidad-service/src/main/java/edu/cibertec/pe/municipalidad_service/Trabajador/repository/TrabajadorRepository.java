package edu.cibertec.pe.municipalidad_service.Trabajador.repository;

import edu.cibertec.pe.municipalidad_service.Trabajador.entity.Trabajador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TrabajadorRepository extends JpaRepository<Trabajador, Long> {
    Optional<Trabajador> findByUsername(String username);
}
