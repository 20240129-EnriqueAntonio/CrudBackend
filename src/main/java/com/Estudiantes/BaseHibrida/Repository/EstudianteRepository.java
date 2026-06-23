package com.Estudiantes.BaseHibrida.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Estudiantes.BaseHibrida.Models.Estudiante;
import com.Estudiantes.BaseHibrida.user.Profesor;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {

    Optional<Estudiante> findByCorreo(String correo);

    List<Estudiante> findAllByProfesor(Profesor profesor);

    Optional<Estudiante> findByIdAndProfesor(Long id, Profesor profesor);
}
