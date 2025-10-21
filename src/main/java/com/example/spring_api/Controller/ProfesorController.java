package com.example.spring_api.Controller;

import com.example.spring_api.Entity.Profesor;
import com.example.spring_api.Entity.dto.ProfesorDto;
import com.example.spring_api.Service.ProfesorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/profesores")
@RequiredArgsConstructor
public class ProfesorController {

    private final ProfesorService profesorService;

    @GetMapping
    public List<ProfesorDto> listarProfesores() {
        return profesorService.listarProfesores()
                .stream()
                .map(p -> new ProfesorDto(p.getId(), p.getNombre(), p.getEmail()))
                .collect(Collectors.toList());
    }

    @PostMapping
    public ProfesorDto crearProfesor(@RequestBody ProfesorDto dto) {
        Profesor profesor = new Profesor();
        profesor.setNombre(dto.getNombre());
        profesor.setEmail(dto.getEmail());
        Profesor creado = profesorService.crearProfesor(profesor);
        return new ProfesorDto(creado.getId(), creado.getNombre(), creado.getEmail());
    }
}