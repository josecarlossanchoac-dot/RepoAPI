package com.taskflow.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ComentarioCreateDTO {
    private String contenido;
    private Long tareaId;
    private Long usuarioId;
}