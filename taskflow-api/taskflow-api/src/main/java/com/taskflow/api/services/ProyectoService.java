package com.taskflow.api.services;

import com.taskflow.api.dto.ProyectoDTO;
import com.taskflow.api.entidades.Proyecto;
import com.taskflow.api.dao.ProyectoDAO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProyectoService {
    
    private final ProyectoDAO proyectoDAO;
    
    public ProyectoDTO crearProyecto(ProyectoDTO dto) {
        Proyecto proyecto = new Proyecto();
        proyecto.setNombre(dto.getNombre());
        proyecto.setDescripcion(dto.getDescripcion());
        proyecto.setFechaInicio(dto.getFechaInicio());
        proyecto.setFechaFin(dto.getFechaFin());
        proyecto.setResponsableId(dto.getResponsableId());
        
        Proyecto guardado = proyectoDAO.save(proyecto);
        return convertirADTO(guardado);
    }
    
    public List<ProyectoDTO> listarTodos() {
        return proyectoDAO.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    public ProyectoDTO obtenerPorId(Long id) {
        Proyecto proyecto = proyectoDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado"));
        return convertirADTO(proyecto);
    }
    
    public ProyectoDTO actualizarProyecto(Long id, ProyectoDTO dto) {
        Proyecto proyecto = proyectoDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado"));
        
        proyecto.setNombre(dto.getNombre());
        proyecto.setDescripcion(dto.getDescripcion());
        proyecto.setFechaInicio(dto.getFechaInicio());
        proyecto.setFechaFin(dto.getFechaFin());
        proyecto.setResponsableId(dto.getResponsableId());
        
        Proyecto actualizado = proyectoDAO.save(proyecto);
        return convertirADTO(actualizado);
    }
    
    public void eliminarProyecto(Long id) {
        proyectoDAO.deleteById(id);
    }
    
    private ProyectoDTO convertirADTO(Proyecto proyecto) {
        ProyectoDTO dto = new ProyectoDTO();
        dto.setId(proyecto.getId());
        dto.setNombre(proyecto.getNombre());
        dto.setDescripcion(proyecto.getDescripcion());
        dto.setFechaInicio(proyecto.getFechaInicio());
        dto.setFechaFin(proyecto.getFechaFin());
        dto.setResponsableId(proyecto.getResponsableId());
        return dto;
    }
}