package com.Estudiantes.BaseHibrida.Controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Estudiantes.BaseHibrida.Dto.LoginRequest;
import com.Estudiantes.BaseHibrida.Dto.RegisterRequest;
import com.Estudiantes.BaseHibrida.Repository.ProfesorRepository;
import com.Estudiantes.BaseHibrida.user.Profesor;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final ProfesorRepository profesorRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthenticationManager authenticationManager,
            ProfesorRepository profesorRepository,
            PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.profesorRepository = profesorRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request, HttpServletRequest httpRequest) {
        Authentication authentication
                = authenticationManager.authenticate(
                        // esto crea un objeto de autenticacion
                        new UsernamePasswordAuthenticationToken(
                                request.getCorreo(),
                                request.getPassword()
                        )
                );
        SecurityContextHolder.getContext().setAuthentication(authentication);  //guarda la autenticacion 

        httpRequest.getSession(true);  //persistencia de sesion
        return "login exitoso  ya entramos ";

    }

    // endpoint para registrar un nuevo profesor/usuario en el sistema
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        // verificamos si ya existe un profesor con ese correo
        if (profesorRepository.findByCorreo(request.getCorreo()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("El correo ya está registrado");
        }

        // creamos el nuevo profesor con la contraseña encriptada
        Profesor nuevoProfesor = new Profesor();
        nuevoProfesor.setCorreo(request.getCorreo());
        nuevoProfesor.setPassword(passwordEncoder.encode(request.getPassword()));
        nuevoProfesor.setNombre(request.getNombre());
        nuevoProfesor.setRole("ADMIN");

        profesorRepository.save(nuevoProfesor);

        return ResponseEntity.status(HttpStatus.CREATED).body("Usuario registrado exitosamente");
    }

    @PostMapping("/logout")
    public String logout(HttpServletRequest request, HttpServletResponse response) {
        // limpiamos el contexto de seguridad para cerrar la sesion del usuario
        SecurityContextHolder.clearContext();

        // invalidamos la sesion para eliminar el contexto de seguridad almacenado en ella
        jakarta.servlet.http.HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        // removemos la cookie de sesion para asegurarnos de que el cliente no la envie en futuras solicitudes
        Cookie cookie = new Cookie("JSESSIONID", "");
        cookie.setPath("/");
        cookie.setHttpOnly(true);
        cookie.setMaxAge(0);
        response.addCookie(cookie);

        return "logout exitoso";
    }

}
