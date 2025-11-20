package com.taskflow.api.controller;

import com.taskflow.api.dto.ProyectoDTO;
import com.taskflow.api.services.ProyectoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
@CrossOrigin(origins = "*") 
@RequiredArgsConstructor
public class ProyectoController {
    
    private final ProyectoService proyectoService;
    
    @PostMapping
    public ResponseEntity<ProyectoDTO> crearProyecto(@RequestBody ProyectoDTO dto) {
        ProyectoDTO creado = proyectoService.crearProyecto(dto);
        return new ResponseEntity<>(creado, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<ProyectoDTO>> listarTodos() {
        List<ProyectoDTO> proyectos = proyectoService.listarTodos();
        return ResponseEntity.ok(proyectos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ProyectoDTO> obtenerPorId(@PathVariable Long id) {
        ProyectoDTO proyecto = proyectoService.obtenerPorId(id);
        return ResponseEntity.ok(proyecto);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ProyectoDTO> actualizarProyecto(@PathVariable Long id, @RequestBody ProyectoDTO dto) {
        ProyectoDTO actualizado = proyectoService.actualizarProyecto(id, dto);
        return ResponseEntity.ok(actualizado);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProyecto(@PathVariable Long id) {
        proyectoService.eliminarProyecto(id);
        return ResponseEntity.noContent().build();
    }
}