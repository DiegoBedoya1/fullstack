package com.example.fullstack.Persistance.Crud;

import com.example.fullstack.Persistance.Entity.Producto;
import org.springframework.data.repository.CrudRepository;

public interface ProductoCrudRepository extends CrudRepository<Producto, Long> {
}
