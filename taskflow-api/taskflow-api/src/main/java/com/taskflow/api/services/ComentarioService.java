package com.taskflow.api.services;

import com.taskflow.api.dto.ComentarioCreateDTO;
import com.taskflow.api.dto.ComentarioDTO;
import com.taskflow.api.entidades.Comentario;
import com.taskflow.api.entidades.Usuario;
import com.taskflow.api.dao.ComentarioDAO;
import com.taskflow.api.dao.TareaDAO;
import com.taskflow.api.dao.UsuarioDAO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ComentarioService {
    
    private final ComentarioDAO comentarioDAO;
    private final TareaDAO tareaDAO;
    private final UsuarioDAO usuarioDAO;
    
    public ComentarioDTO crearComentario(ComentarioCreateDTO createDTO) {
        // Validar que la tarea existe
        if (!tareaDAO.existsById(createDTO.getTareaId())) {
            throw new RuntimeException("La tarea no existe");
        }
        
        // Validar que el usuario existe
        if (!usuarioDAO.existsById(createDTO.getUsuarioId())) {
            throw new RuntimeException("El usuario no existe");
        }
        
        Comentario comentario = new Comentario();
        comentario.setContenido(createDTO.getContenido());
        comentario.setTareaId(createDTO.getTareaId());
        comentario.setUsuarioId(createDTO.getUsuarioId());
        
        Comentario guardado = comentarioDAO.save(comentario);
        return convertirADTO(guardado);
    }
    
    public List<ComentarioDTO> listarTodos() {
        return comentarioDAO.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    public List<ComentarioDTO> listarPorTarea(Long tareaId) {
        return comentarioDAO.findByTareaIdOrderByFechaCreacionDesc(tareaId).stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    public List<ComentarioDTO> listarPorUsuario(Long usuarioId) {
        return comentarioDAO.findByUsuarioId(usuarioId).stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    public ComentarioDTO obtenerPorId(Long id) {
        Comentario comentario = comentarioDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Comentario no encontrado"));
        return convertirADTO(comentario);
    }
    
    public ComentarioDTO actualizarComentario(Long id, ComentarioDTO dto) {
        Comentario comentario = comentarioDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Comentario no encontrado"));
        
        comentario.setContenido(dto.getContenido());
        
        Comentario actualizado = comentarioDAO.save(comentario);
        return convertirADTO(actualizado);
    }
    
    public void eliminarComentario(Long id) {
        comentarioDAO.deleteById(id);
    }
    
    private ComentarioDTO convertirADTO(Comentario comentario) {
        ComentarioDTO dto = new ComentarioDTO();
        dto.setId(comentario.getId());
        dto.setContenido(comentario.getContenido());
        dto.setFechaCreacion(comentario.getFechaCreacion());
        dto.setFechaActualizacion(comentario.getFechaActualizacion());
        dto.setTareaId(comentario.getTareaId());
        dto.setUsuarioId(comentario.getUsuarioId());
        
        // Obtener el nombre del usuario (para mostrar en el frontend)
        usuarioDAO.findById(comentario.getUsuarioId()).ifPresent(usuario -> {
            dto.setNombreUsuario(usuario.getNombre() + " " + usuario.getApellidos());
        });
        
        return dto;
    }
}