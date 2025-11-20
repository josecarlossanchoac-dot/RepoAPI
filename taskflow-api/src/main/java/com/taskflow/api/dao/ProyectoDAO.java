package com.taskflow.api.dao;

import com.taskflow.api.entidades.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProyectoDAO extends JpaRepository<Proyecto, Long> {
    
}