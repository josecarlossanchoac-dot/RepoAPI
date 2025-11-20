package com.taskflow.api.services;

import com.taskflow.api.dto.RolDTO;
import com.taskflow.api.entidades.Rol;
import com.taskflow.api.dao.RolDAO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RolService {
    
    private final RolDAO rolDAO;
    
    public RolDTO crearRol(RolDTO dto) {
        if (rolDAO.existsByNombre(dto.getNombre())) {
            throw new RuntimeException("El rol ya existe");
        }
        
        Rol rol = new Rol();
        rol.setNombre(dto.getNombre());
        rol.setDescripcion(dto.getDescripcion());
        
        Rol guardado = rolDAO.save(rol);
        return convertirADTO(guardado);
    }
    
    public List<RolDTO> listarTodos() {
        return rolDAO.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    public RolDTO obtenerPorId(Long id) {
        Rol rol = rolDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));
        return convertirADTO(rol);
    }
    
    public RolDTO obtenerPorNombre(String nombre) {
        Rol rol = rolDAO.findByNombre(nombre)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));
        return convertirADTO(rol);
    }
    
    public RolDTO actualizarRol(Long id, RolDTO dto) {
        Rol rol = rolDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));
        
        rol.setNombre(dto.getNombre());
        rol.setDescripcion(dto.getDescripcion());
        
        Rol actualizado = rolDAO.save(rol);
        return convertirADTO(actualizado);
    }
    
    public void eliminarRol(Long id) {
        rolDAO.deleteById(id);
    }
    
    private RolDTO convertirADTO(Rol rol) {
        RolDTO dto = new RolDTO();
        dto.setId(rol.getId());
        dto.setNombre(rol.getNombre());
        dto.setDescripcion(rol.getDescripcion());
        return dto;
    }
}