package com.taskflow.api.dao;

import com.taskflow.api.entidades.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TareaDAO extends JpaRepository<Tarea, Long> {
    List<Tarea> findByProyectoId(Long proyectoId);
    List<Tarea> findByAsignadoA(Long asignadoA);
    List<Tarea> findByEstado(String estado);
}