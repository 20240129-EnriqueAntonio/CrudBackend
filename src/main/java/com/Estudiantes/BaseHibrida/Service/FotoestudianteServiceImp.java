package com.Estudiantes.BaseHibrida.Service;

import java.io.IOException;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.Estudiantes.BaseHibrida.Models.FotosEstudiantes;
import com.Estudiantes.BaseHibrida.Repository.FotosRepository;

@Service
public class FotoestudianteServiceImp implements FotoestudianteService {

    private final FotosRepository fotosRepository;

    public FotoestudianteServiceImp(FotosRepository fotosRepository) {
        this.fotosRepository = fotosRepository;
    }

    @Override
    public FotosEstudiantes guardarFoto(Long estudianteId, MultipartFile file) throws IOException {

        FotosEstudiantes foto
                = fotosRepository.findByEstudianteId(estudianteId)
                        .orElse(new FotosEstudiantes());
        foto.setEstudianteId(estudianteId);

        foto.setImagen(file.getBytes());

        foto.setTipo(file.getContentType());

        return fotosRepository.save(foto);

    }

    @Override
    public FotosEstudiantes obtenerFotoPorEstudiante(Long estudianteId) {

        return fotosRepository.findByEstudianteId(estudianteId)
                .orElseThrow(() -> new RuntimeException("Foto no encontrada"));
    }

    @Override
    public void eliminarFotoPorEstudiante(Long estudianteId) {
        // Eliminar todas las fotos asociadas a un estudiante
        fotosRepository.deleteByEstudianteId(estudianteId);
    }

}
