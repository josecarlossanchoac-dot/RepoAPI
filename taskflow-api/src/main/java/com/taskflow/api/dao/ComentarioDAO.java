package com.taskflow.api.dao;

import com.taskflow.api.entidades.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ComentarioDAO extends JpaRepository<Comentario, Long> {
    List<Comentario> findByTareaId(Long tareaId);
    List<Comentario> findByUsuarioId(Long usuarioId);
    List<Comentario> findByTareaIdOrderByFechaCreacionDesc(Long tareaId);
}