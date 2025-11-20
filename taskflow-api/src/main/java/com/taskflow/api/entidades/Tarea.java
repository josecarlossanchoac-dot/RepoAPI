package com.taskflow.api.entidades;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.time.LocalDate;

@Entity
@Table(name = "tareas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tarea {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String titulo;
    
    @Column(columnDefinition = "TEXT")
    private String descripcion;
    
    @Column(name = "fecha_limite")
    private LocalDate fechaLimite;
    
    @Column(name = "estado")
    private String estado; // estados: PENDIENTE, EN_PROGRESO, BLOQUEADA, COMPLETADA
    
    @Column(name = "prioridad")
    private String prioridad;  //prioridad:  BAJA, MEDIA, ALTA, URGENTE
    
    @Column(name = "proyecto_id")
    private Long proyectoId;
    
    @Column(name = "asignado_a")
    private Long asignadoA; // ID del usuario asignado
}