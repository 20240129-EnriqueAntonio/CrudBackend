package com.Estudiantes.BaseHibrida.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Estudiantes.BaseHibrida.user.Profesor;

public interface ProfesorRepository extends JpaRepository<Profesor, Long> {

    Optional<Profesor> findByCorreo(String correo);

}
