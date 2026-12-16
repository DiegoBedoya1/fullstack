package com.example.fullstack.Persistance.Crud;

import com.example.fullstack.Persistance.Entity.Usuario;
import org.springframework.data.repository.CrudRepository;

public interface UsuarioCrudRepository extends CrudRepository<Usuario, Long> {
}
