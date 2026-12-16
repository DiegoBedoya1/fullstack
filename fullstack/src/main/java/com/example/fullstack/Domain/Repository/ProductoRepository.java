package com.example.fullstack.Domain.Repository;

import org.springframework.stereotype.Repository;

import com.example.fullstack.Persistance.Crud.ProductoCrudRepository;
import com.example.fullstack.Persistance.Mapper.ProductoMapper;

import lombok.AllArgsConstructor;
import com.example.fullstack.Domain.DTO.Product;
import java.util.List;
import com.example.fullstack.Persistance.Entity.Producto;

@Repository 
@AllArgsConstructor 
public class ProductoRepository implements ProductRepository{

    private final ProductoCrudRepository crud;
    private final ProductoMapper mapper;

    @Override 
    public List<Product> showAll(){
        return mapper.toProducts((List<Producto>)crud.findAll());
    }

    @Override 
    public Product create(Product product){
        Product p = new Product(
            null,
            product.getName(),
            product.getCategory(),
            product.getPrice(),
            product.getStock()
        );
        Producto producto = mapper.toProducto(p);
        return mapper.toProduct(crud.save(producto));
    }

    @Override 
    public Product showOne(Long id){
        return mapper.toProduct(crud.findById(id).orElseThrow(() -> new RuntimeException("No se ha encontrado el producto")));
    }
    
}
