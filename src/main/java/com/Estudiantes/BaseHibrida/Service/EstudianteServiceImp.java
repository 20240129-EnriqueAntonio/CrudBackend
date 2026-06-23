package com.Estudiantes.BaseHibrida.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Estudiantes.BaseHibrida.Models.Estudiante;
import com.Estudiantes.BaseHibrida.Repository.EstudianteRepository;
import com.Estudiantes.BaseHibrida.user.Profesor;

@Service
public class EstudianteServiceImp implements EstudianteService {

    private final EstudianteRepository estudianteRepository;
    private final FotoestudianteServiceImp fotoestudianteService;

    public EstudianteServiceImp(EstudianteRepository estudianteRepository, FotoestudianteServiceImp fotoestudianteService) {
        this.estudianteRepository = estudianteRepository;
        this.fotoestudianteService = fotoestudianteService;
    }

    @Override
    public List<Estudiante> listarEstudiantes() {
        return estudianteRepository.findAll();
    }

    @Override
    public List<Estudiante> listarEstudiantesPorProfesor(Profesor profesor) {
        return estudianteRepository.findAllByProfesor(profesor);
    }

    @Override
    public Estudiante guardarEstudiante(
            Estudiante estudiante,
            Profesor profesor
    ) {
        if (estudianteRepository.findByCorreo(estudiante.getCorreo()).isPresent()) {
            throw new RuntimeException(
                    "El correo ya existe. Intebta con otro correo ");
        }
        estudiante.setProfesor(profesor);
        return estudianteRepository.save(estudiante);
    }

    @Override
    public Estudiante actualizarEstudiante(Long id, Estudiante estudiante, Profesor profesor) {
        Estudiante estudianteExistente = estudianteRepository.findByIdAndProfesor(id, profesor).orElse(null);
        if (estudianteExistente != null) {
            estudianteExistente.setNombre(estudiante.getNombre());
            estudianteExistente.setCorreo(estudiante.getCorreo());
            estudianteExistente.setEdad(estudiante.getEdad());
            estudianteExistente.setCarrera(estudiante.getCarrera());
            estudianteExistente.setGrado(estudiante.getGrado());
            estudianteExistente.setGrupo(estudiante.getGrupo());
            return estudianteRepository.save(estudianteExistente);
        }
        return null;
    }

    @Override
    public void eliminarEstudiante(Long id) {
        try {
            // Eliminar fotos asociadas
            fotoestudianteService.eliminarFotoPorEstudiante(id);
        } catch (Exception e) {
            System.out.println("Aviso: No se pudieron eliminar las fotos del estudiante: " + e.getMessage());
        }
        // Eliminar estudiante
        estudianteRepository.deleteById(id);
    }

    @Override
    public Estudiante obtenerEstudiantePorId(Long id) {
        return estudianteRepository.findById(id).orElse(null);
    }

    @Override
    public Estudiante obtenerEstudiantePorId(Long id, Profesor profesor) {
        return estudianteRepository.findByIdAndProfesor(id, profesor).orElse(null);
    }

}
