package com.Estudiantes.BaseHibrida.Controllers;

import java.io.IOException;
import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.Estudiantes.BaseHibrida.Models.Estudiante;
import com.Estudiantes.BaseHibrida.Models.FotosEstudiantes;
import com.Estudiantes.BaseHibrida.Repository.ProfesorRepository;
import com.Estudiantes.BaseHibrida.Service.EstudianteServiceImp;
import com.Estudiantes.BaseHibrida.Service.FotoestudianteServiceImp;
import com.Estudiantes.BaseHibrida.user.Profesor;

@RestController
@RequestMapping("Api/Students")
public class EstudiantesController {

    private final EstudianteServiceImp estudianteService;
    private final FotoestudianteServiceImp fotosService;
    private final ProfesorRepository profesorRepository;

    public EstudiantesController(EstudianteServiceImp estudianteService, FotoestudianteServiceImp fotosService,
            ProfesorRepository profesorRepository) {
        this.estudianteService = estudianteService;
        this.fotosService = fotosService;
        this.profesorRepository = profesorRepository;
    }

    private Profesor obtenerProfesorAutenticado() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || authentication.getName() == null) {
            throw new RuntimeException("Profesor no autenticado");
        }
        return profesorRepository.findByCorreo(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado"));
    }

    // CRUD Estudiantes (SQL)
    @GetMapping("/listar")
    public List<Estudiante> listarEstudiantes() {
        Profesor profesor = obtenerProfesorAutenticado();
        return estudianteService.listarEstudiantesPorProfesor(profesor);
    }

    @PostMapping("/crear")
    public ResponseEntity<?> crearEstudiante(@RequestBody Estudiante estudiante) {
        try {
            Profesor profesor = obtenerProfesorAutenticado();
            Estudiante nuevo = estudianteService.guardarEstudiante(estudiante, profesor);
            return ResponseEntity.ok(nuevo);
        } catch (RuntimeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<?> actualizarEstudiante(@PathVariable Long id, @RequestBody Estudiante estudiante) {
        Profesor profesor = obtenerProfesorAutenticado();
        Estudiante actualizado = estudianteService.actualizarEstudiante(id, estudiante, profesor);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<?> eliminarEstudiante(@PathVariable Long id) {
        // Optional: only allow deleting students belonging to the authenticated professor
        estudianteService.eliminarEstudiante(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/fotos/{estudianteId}")
    public ResponseEntity<?> guardarFoto(@PathVariable Long estudianteId, @RequestParam("file") MultipartFile file) {
        try {
            FotosEstudiantes foto = fotosService.guardarFoto(estudianteId, file);
            return ResponseEntity.ok(foto);

        } catch (IOException e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @GetMapping("/fotos/{estudianteId}")
    public ResponseEntity<byte[]> obtenerFoto(@PathVariable Long estudianteId) {
        FotosEstudiantes foto = fotosService.obtenerFotoPorEstudiante(estudianteId);
        return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG)
                .body(foto.getImagen());
    }

}
