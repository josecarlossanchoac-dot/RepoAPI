package com.taskflow.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {
    private Long id;
    private String nombre;
    private String apellidos;
    private String email;
    private String telefono;
    private Long rolId;
    private String rolNombre; // muestra nombre de rol
    private LocalDateTime fechaRegistro;
    private Boolean activo;
    //contraseña no se muestrta 
}