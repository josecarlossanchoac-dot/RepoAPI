package com.taskflow.api.controller;

import com.taskflow.api.dto.ComentarioCreateDTO;
import com.taskflow.api.dto.ComentarioDTO;
import com.taskflow.api.services.ComentarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/comentarios")
@RequiredArgsConstructor
public class ComentarioController {
    
    private final ComentarioService comentarioService;
    
    @PostMapping
    public ResponseEntity<ComentarioDTO> crearComentario(@RequestBody ComentarioCreateDTO createDTO) {
        ComentarioDTO creado = comentarioService.crearComentario(createDTO);
        return new ResponseEntity<>(creado, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<ComentarioDTO>> listarTodos() {
        List<ComentarioDTO> comentarios = comentarioService.listarTodos();
        return ResponseEntity.ok(comentarios);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ComentarioDTO> obtenerPorId(@PathVariable Long id) {
        ComentarioDTO comentario = comentarioService.obtenerPorId(id);
        return ResponseEntity.ok(comentario);
    }
    
    @GetMapping("/tarea/{tareaId}")
    public ResponseEntity<List<ComentarioDTO>> listarPorTarea(@PathVariable Long tareaId) {
        List<ComentarioDTO> comentarios = comentarioService.listarPorTarea(tareaId);
        return ResponseEntity.ok(comentarios);
    }
    
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<ComentarioDTO>> listarPorUsuario(@PathVariable Long usuarioId) {
        List<ComentarioDTO> comentarios = comentarioService.listarPorUsuario(usuarioId);
        return ResponseEntity.ok(comentarios);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ComentarioDTO> actualizarComentario(@PathVariable Long id, @RequestBody ComentarioDTO dto) {
        ComentarioDTO actualizado = comentarioService.actualizarComentario(id, dto);
        return ResponseEntity.ok(actualizado);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarComentario(@PathVariable Long id) {
        comentarioService.eliminarComentario(id);
        return ResponseEntity.noContent().build();
    }
}