package com.example.fullstack.Domain.Repository;

import com.example.fullstack.Domain.DTO.Product;
import java.util.List;

public interface ProductRepository {

    List<Product> showAll();
    Product create(Product product);
    Product showOne(Long id);
}
