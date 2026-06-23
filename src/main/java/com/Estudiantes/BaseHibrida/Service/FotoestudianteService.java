package com.Estudiantes.BaseHibrida.Service;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

import com.Estudiantes.BaseHibrida.Models.FotosEstudiantes;

public interface FotoestudianteService {

    FotosEstudiantes guardarFoto(Long estudianteid, MultipartFile file) throws IOException;

    FotosEstudiantes obtenerFotoPorEstudiante(Long estudianteId);

    void eliminarFotoPorEstudiante(Long estudianteId);
}
