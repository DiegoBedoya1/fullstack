package com.example.fullstack.Domain.Repository;

import com.example.fullstack.Domain.DTO.User;
import com.example.fullstack.Persistance.Crud.UsuarioCrudRepository;
import com.example.fullstack.Persistance.Entity.Usuario;
import com.example.fullstack.Persistance.Mapper.UsuarioMapper;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
public class UsuarioRepository implements UserRepository{

    private final UsuarioCrudRepository crud;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioMapper mapper;

    @Override
    public User create(User user){
        if(crud.findByCorreo(user.getEmail()).isPresent()){
            throw new RuntimeException("el usuario ya esta registrado");
        }

        User u = new User(
                null,
                user.getName(),
                user.getEmail(),
                passwordEncoder.encode(user.getPassword()),
                "USUARIO"
        );
        Usuario usuario = mapper.toUsuario(u);
        return mapper.toUser(crud.save(usuario));
    }
}
