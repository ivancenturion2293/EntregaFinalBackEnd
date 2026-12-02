package com.techlab.repository;

import com.techlab.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    Optional<Product> findByNombreContainingIgnoreCase(String nombre);
}