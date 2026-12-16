package com.example.fullstack.Domain.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.fullstack.Domain.DTO.Product;
import com.example.fullstack.Domain.Repository.ProductRepository;

import lombok.AllArgsConstructor;

@Service 
@AllArgsConstructor 
public class ProductService {

    private final ProductRepository repo;

    public List<Product> showAll(){
        return repo.showAll();
    }

    public Product create(Product product){
        return repo.create(product);
    }
    
    public Product showOne(Long id){
        return repo.showOne(id);
    }
}
