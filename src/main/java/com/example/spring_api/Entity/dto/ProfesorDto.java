package com.example.spring_api.Entity.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfesorDto {

    private Long id;
    private String nombre;
    private String email;
}
