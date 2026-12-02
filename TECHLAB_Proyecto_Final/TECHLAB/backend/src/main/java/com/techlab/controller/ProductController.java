package com.techlab.controller;

import com.techlab.model.Product;
import com.techlab.service.StoreService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/productos")
public class ProductController {
    private final StoreService s;

    public ProductController(StoreService s) {
        this.s = s;
    }

    @GetMapping
    public List<Product> all() {
        return s.products();
    }

    @GetMapping("/{id}")
    public Product one(@PathVariable Integer id) {
        return s.product(id);
    }

    @GetMapping("/buscar")
    public List<Product> search(@RequestParam String nombre) {
        return s.products().stream().filter(p -> p.getNombre().toLowerCase().contains(nombre.toLowerCase())).toList();
    }

    @PostMapping
    public Product create(@Valid @RequestBody Product p) {
        return s.saveProduct(p);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Integer id, @Valid @RequestBody Product p) {
        p.setId(id);
        return s.saveProduct(p);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Integer id) {
        s.deleteProduct(id);
        return Map.of("mensaje", "Producto eliminado");
    }
}
