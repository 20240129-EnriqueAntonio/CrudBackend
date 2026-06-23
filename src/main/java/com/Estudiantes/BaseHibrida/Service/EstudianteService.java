package com.Estudiantes.BaseHibrida.Service;

import java.util.List;

import com.Estudiantes.BaseHibrida.Models.Estudiante;
import com.Estudiantes.BaseHibrida.user.Profesor;

public interface EstudianteService {

    List<Estudiante> listarEstudiantes();

    List<Estudiante> listarEstudiantesPorProfesor(Profesor profesor);

    Estudiante guardarEstudiante(Estudiante estudiante, Profesor profesor);

    Estudiante actualizarEstudiante(Long id, Estudiante estudiante, Profesor profesor);

    void eliminarEstudiante(Long id);

    Estudiante obtenerEstudiantePorId(Long id);

    Estudiante obtenerEstudiantePorId(Long id, Profesor profesor);
}
