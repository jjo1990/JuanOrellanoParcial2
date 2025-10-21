package com.example.spring_api.Controller;

import com.example.spring_api.Entity.Curso;
import com.example.spring_api.Entity.dto.*;
import com.example.spring_api.Service.CursoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cursos")
@RequiredArgsConstructor
public class CursoController {

    private final CursoService cursoService;

    @GetMapping
    public List<CursoResponse> listarCursos() {
        return cursoService.listarCursos().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @PostMapping
    public CursoResponse crearCurso(@RequestBody CrearCursoRequest request) {
        Curso curso = cursoService.crearCurso(request.getNombre(), request.getProfesorId());
        return toDto(curso);
    }

    @PostMapping("/{id}/estudiantes")
    public CursoResponse asignarEstudiantes(
            @PathVariable Long id,
            @RequestBody AsignarEstudiantesRequest request) {
        // Ahora request.getEstudianteIds() es List<Long>
        Curso curso = cursoService.asignarEstudiantes(id, request.getEstudianteIds());
        return toDto(curso);
    }

    private CursoResponse toDto(Curso curso) {
        return CursoResponse.builder()
                .id(curso.getId())
                .nombre(curso.getNombre())
                .profesor(new ProfesorDto(
                        curso.getProfesor().getId(),
                        curso.getProfesor().getNombre(),
                        curso.getProfesor().getEmail()
                ))
                .estudiantes(curso.getEstudiantes().stream()
                        .map(e -> new EstudianteDto(e.getId(), e.getNombre(), e.getMatricula()))
                        .collect(Collectors.toSet()))
                .build();
    }
}
