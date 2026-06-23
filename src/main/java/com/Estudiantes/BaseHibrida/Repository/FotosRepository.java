package com.Estudiantes.BaseHibrida.Repository;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.Estudiantes.BaseHibrida.Models.FotosEstudiantes;
public interface FotosRepository extends MongoRepository<FotosEstudiantes, String> {
    void deleteByEstudianteId(Long estudianteId);
       Optional<FotosEstudiantes> findByEstudianteId(Long estudianteId);
}
