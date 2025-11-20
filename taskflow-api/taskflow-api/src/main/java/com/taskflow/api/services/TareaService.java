package com.taskflow.api.services;

import com.taskflow.api.dto.TareaDTO;
import com.taskflow.api.entidades.Tarea;
import com.taskflow.api.dao.TareaDAO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TareaService {
    
    private final TareaDAO tareaDAO;
    
    public TareaDTO crearTarea(TareaDTO dto) {
        Tarea tarea = new Tarea();
        tarea.setTitulo(dto.getTitulo());
        tarea.setDescripcion(dto.getDescripcion());
        tarea.setFechaLimite(dto.getFechaLimite());
        tarea.setEstado(dto.getEstado() != null ? dto.getEstado() : "PENDIENTE");
        tarea.setPrioridad(dto.getPrioridad());
        tarea.setProyectoId(dto.getProyectoId());
        tarea.setAsignadoA(dto.getAsignadoA());
        
        Tarea guardada = tareaDAO.save(tarea);
        return convertirADTO(guardada);
    }
    
    public List<TareaDTO> listarTodas() {
        return tareaDAO.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    public List<TareaDTO> listarPorProyecto(Long proyectoId) {
        return tareaDAO.findByProyectoId(proyectoId).stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    public List<TareaDTO> listarPorUsuario(Long usuarioId) {
        return tareaDAO.findByAsignadoA(usuarioId).stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    public List<TareaDTO> listarPorEstado(String estado) {
        return tareaDAO.findByEstado(estado).stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    public TareaDTO obtenerPorId(Long id) {
        Tarea tarea = tareaDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));
        return convertirADTO(tarea);
    }
    
    public TareaDTO actualizarTarea(Long id, TareaDTO dto) {
        Tarea tarea = tareaDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));
        
        tarea.setTitulo(dto.getTitulo());
        tarea.setDescripcion(dto.getDescripcion());
        tarea.setFechaLimite(dto.getFechaLimite());
        tarea.setEstado(dto.getEstado());
        tarea.setPrioridad(dto.getPrioridad());
        tarea.setProyectoId(dto.getProyectoId());
        tarea.setAsignadoA(dto.getAsignadoA());
        
        Tarea actualizada = tareaDAO.save(tarea);
        return convertirADTO(actualizada);
    }
    
    public void eliminarTarea(Long id) {
        tareaDAO.deleteById(id);
    }
    
    private TareaDTO convertirADTO(Tarea tarea) {
        TareaDTO dto = new TareaDTO();
        dto.setId(tarea.getId());
        dto.setTitulo(tarea.getTitulo());
        dto.setDescripcion(tarea.getDescripcion());
        dto.setFechaLimite(tarea.getFechaLimite());
        dto.setEstado(tarea.getEstado());
        dto.setPrioridad(tarea.getPrioridad());
        dto.setProyectoId(tarea.getProyectoId());
        dto.setAsignadoA(tarea.getAsignadoA());
        return dto;
    }
}