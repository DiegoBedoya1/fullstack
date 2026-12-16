package com.example.fullstack.Domain.Service;

import com.example.fullstack.Persistance.Crud.UsuarioCrudRepository;
import com.example.fullstack.Persistance.Entity.Usuario;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomUserDetailService implements UserDetailsService {

    private final UsuarioCrudRepository usuarioCrud;

    @Override
    public UserDetails loadUserByUsername(@NonNull String correo) throws UsernameNotFoundException {
        Usuario usuario = usuarioCrud.findByCorreo(correo)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        return User.withUsername(usuario.getCorreo())
                .password(usuario.getContrasenia())
                .authorities("ROLE_"+usuario.getRol())
                .build();
    }
}
