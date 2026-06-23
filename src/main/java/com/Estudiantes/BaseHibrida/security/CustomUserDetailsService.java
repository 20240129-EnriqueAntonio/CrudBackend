package com.Estudiantes.BaseHibrida.security;

import java.util.List;
import java.util.Optional;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.Estudiantes.BaseHibrida.Repository.ProfesorRepository;
import com.Estudiantes.BaseHibrida.user.Profesor;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final ProfesorRepository profesorRepository;

    public CustomUserDetailsService(ProfesorRepository profesorRepository) {
        this.profesorRepository = profesorRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String correo)
            throws UsernameNotFoundException {
        Optional<Profesor> optionalUser = profesorRepository.findByCorreo(correo);
        if (optionalUser.isPresent()) {

            Profesor user = optionalUser.get();
            return new org.springframework.security.core.userdetails.User(
                    user.getCorreo(), //le entregamos correo y contrase/a 
                    user.getPassword(),
                    List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole()))
            );
        } else {
            throw new UsernameNotFoundException("usuario no encontrado");
        }

    }

}
