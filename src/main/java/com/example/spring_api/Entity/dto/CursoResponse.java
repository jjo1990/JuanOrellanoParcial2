package com.example.spring_api.Entity.dto;

import lombok.*;

import java.util.ArrayList;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CursoResponse {
    private Long id;
    private String nombre;
    private ProfesorDto profesor;
    private Set<EstudianteDto> estudiantes;
    //alternativa private ArrayList<EstudianteDto> estudiantes;
}