package com.gustavo.actividades.repository;

import com.gustavo.actividades.model.Actividad;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActividadRepository extends JpaRepository<Actividad, Long> {
}
