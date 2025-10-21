package com.example.spring_api.Controller;

import com.example.spring_api.Entity.Curso;
import com.example.spring_api.Entity.Estudiante;
import com.example.spring_api.Entity.dto.EstudianteDto;
import com.example.spring_api.Service.CursoService;
import com.example.spring_api.Service.EstudianteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/estudiantes")
@RequiredArgsConstructor
public class EstudianteController {

    private final EstudianteService estudianteService;
    private final CursoService cursoService;

    @GetMapping
    public List<EstudianteDto> listarEstudiantes() {
        return estudianteService.listarEstudiantes()
                .stream()
                .map(e -> new EstudianteDto(e.getId(), e.getNombre(), e.getMatricula()))
                .collect(Collectors.toList());
    }

    @PostMapping
    public EstudianteDto crearEstudiante(@RequestBody EstudianteDto dto) {
        Estudiante e = new Estudiante();
        e.setNombre(dto.getNombre());
        e.setMatricula(dto.getMatricula());
        Estudiante creado = estudianteService.crearEstudiante(e);
        return new EstudianteDto(creado.getId(), creado.getNombre(), creado.getMatricula());
    }

    @GetMapping("/{id}/cursos")
    public List<String> cursosDeEstudiante(@PathVariable Long id) {
        List<Curso> cursos = cursoService.cursosDeEstudiante(id);
        return cursos.stream().map(Curso::getNombre).collect(Collectors.toList());
    }
}