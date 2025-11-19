package edu.cibertec.pe.municipalidad_service.Area.repository;

import edu.cibertec.pe.municipalidad_service.Area.entity.Area;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AreaRepository extends JpaRepository<Area, Long> {

    boolean existsByNombreArea(String nombreArea);
}
