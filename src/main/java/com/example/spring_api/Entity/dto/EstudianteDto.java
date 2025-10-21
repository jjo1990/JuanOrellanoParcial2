package com.example.spring_api.Entity.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EstudianteDto {
    private Long id;
    private String nombre;
    private String matricula;
}