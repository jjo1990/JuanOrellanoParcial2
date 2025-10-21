package com.example.spring_api.Service;

import com.example.spring_api.Entity.Curso;
import com.example.spring_api.Entity.Estudiante;
import com.example.spring_api.Entity.Profesor;
import com.example.spring_api.Repository.CursoRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CursoService {

    private final CursoRepository cursoRepository;
    private final ProfesorService profesorService;
    private final EstudianteService estudianteService;

    public List<Curso> listarCursos() {
        return cursoRepository.findAll();
    }

    @Transactional
    public Curso crearCurso(String nombre, Long profesorId) {
        Profesor profesor = profesorService.buscarPorId(profesorId);
        Curso curso = Curso.builder()
                .nombre(nombre)
                .profesor(profesor)
                .build();
        return cursoRepository.save(curso);
    }

    @Transactional
    public Curso asignarEstudiantes(Long cursoId, List<Long> estudianteIds) {
        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        List<Estudiante> estudiantes = estudianteIds.stream()
                .map(estudianteService::buscarPorId)
                .toList();

        curso.getEstudiantes().addAll(estudiantes);
        return cursoRepository.save(curso);
    }

    public List<Curso> cursosDeEstudiante(Long estudianteId) {
        Estudiante estudiante = estudianteService.buscarPorId(estudianteId);
        return cursoRepository.findByEstudiantesContains(estudiante);
    }
}