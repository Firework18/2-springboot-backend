package com.alessandro.curso.java.springboot.backend.repositories;

import com.alessandro.curso.java.springboot.backend.entities.Product;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepository extends CrudRepository<Product,Long> {
}
