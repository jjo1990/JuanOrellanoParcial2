package com.example.spring_api.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder

public class Profesor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String nombre;
    private String email;

    @OneToMany(mappedBy = "profesor",cascade = CascadeType.ALL)
    private List<Curso> Cursos= new ArrayList<>();

}
