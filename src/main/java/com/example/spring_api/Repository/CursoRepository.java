package com.example.spring_api.Repository;

import com.example.spring_api.Entity.Curso;
import com.example.spring_api.Entity.Estudiante;
import com.example.spring_api.Entity.Profesor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CursoRepository extends JpaRepository<Curso,Long> {

    List<Curso> findByEstudiantesContains(Estudiante estudiante);
}
