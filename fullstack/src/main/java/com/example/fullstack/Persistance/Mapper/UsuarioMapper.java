package com.example.fullstack.Persistance.Mapper;

import com.example.fullstack.Domain.DTO.User;
import com.example.fullstack.Persistance.Entity.Usuario;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    @Mappings({
            @Mapping(source = "nombre", target = "name"),
            @Mapping(source = "correo", target = "email"),
            @Mapping(target = "password", ignore = true),
            @Mapping(source = "rol", target = "role")
    })
    User toUser(Usuario usuario);

    @InheritInverseConfiguration
    @Mapping(source = "password", target = "contrasenia")
    Usuario toUsuario(User user);
}
