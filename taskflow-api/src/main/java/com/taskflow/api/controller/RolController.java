package com.taskflow.api.controller;

import com.taskflow.api.dto.RolDTO;
import com.taskflow.api.services.RolService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
public class RolController {
    
    private final RolService rolService;
    
    @PostMapping
    public ResponseEntity<RolDTO> crearRol(@RequestBody RolDTO dto) {
        RolDTO creado = rolService.crearRol(dto);
        return new ResponseEntity<>(creado, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<RolDTO>> listarTodos() {
        List<RolDTO> roles = rolService.listarTodos();
        return ResponseEntity.ok(roles);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<RolDTO> obtenerPorId(@PathVariable Long id) {
        RolDTO rol = rolService.obtenerPorId(id);
        return ResponseEntity.ok(rol);
    }
    
    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<RolDTO> obtenerPorNombre(@PathVariable String nombre) {
        RolDTO rol = rolService.obtenerPorNombre(nombre);
        return ResponseEntity.ok(rol);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<RolDTO> actualizarRol(@PathVariable Long id, @RequestBody RolDTO dto) {
        RolDTO actualizado = rolService.actualizarRol(id, dto);
        return ResponseEntity.ok(actualizado);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarRol(@PathVariable Long id) {
        rolService.eliminarRol(id);
        return ResponseEntity.noContent().build();
    }
}