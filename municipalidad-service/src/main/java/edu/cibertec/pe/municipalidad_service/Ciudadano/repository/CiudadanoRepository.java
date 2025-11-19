package edu.cibertec.pe.municipalidad_service.Ciudadano.repository;

import edu.cibertec.pe.municipalidad_service.Ciudadano.entity.Ciudadano;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CiudadanoRepository extends JpaRepository<Ciudadano, Long> {
    Optional<Ciudadano> findByUsername(String username);
}