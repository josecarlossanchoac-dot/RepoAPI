package com.taskflow.api.controller;

import com.taskflow.api.dto.TareaDTO;
import com.taskflow.api.services.TareaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@CrossOrigin(origins = "*") 
@RequestMapping("/api/tareas")
@RequiredArgsConstructor
public class TareaController {
    
    private final TareaService tareaService;
    
    @PostMapping
    public ResponseEntity<TareaDTO> crearTarea(@RequestBody TareaDTO dto) {
        TareaDTO creada = tareaService.crearTarea(dto);
        return new ResponseEntity<>(creada, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<TareaDTO>> listarTodas() {
        List<TareaDTO> tareas = tareaService.listarTodas();
        return ResponseEntity.ok(tareas);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<TareaDTO> obtenerPorId(@PathVariable Long id) {
        TareaDTO tarea = tareaService.obtenerPorId(id);
        return ResponseEntity.ok(tarea);
    }
    
    @GetMapping("/proyecto/{proyectoId}")
    public ResponseEntity<List<TareaDTO>> listarPorProyecto(@PathVariable Long proyectoId) {
        List<TareaDTO> tareas = tareaService.listarPorProyecto(proyectoId);
        return ResponseEntity.ok(tareas);
    }
    
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<TareaDTO>> listarPorUsuario(@PathVariable Long usuarioId) {
        List<TareaDTO> tareas = tareaService.listarPorUsuario(usuarioId);
        return ResponseEntity.ok(tareas);
    }
    
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<TareaDTO>> listarPorEstado(@PathVariable String estado) {
        List<TareaDTO> tareas = tareaService.listarPorEstado(estado);
        return ResponseEntity.ok(tareas);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<TareaDTO> actualizarTarea(@PathVariable Long id, @RequestBody TareaDTO dto) {
        TareaDTO actualizada = tareaService.actualizarTarea(id, dto);
        return ResponseEntity.ok(actualizada);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTarea(@PathVariable Long id) {
        tareaService.eliminarTarea(id);
        return ResponseEntity.noContent().build();
    }
}