package com.techlab.controller;

import com.techlab.model.Category;
import com.techlab.service.StoreService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/categorias")
public class CategoryController {
    private final StoreService s;

    public CategoryController(StoreService s) {
        this.s = s;
    }

    @GetMapping
    public List<Category> all() {
        return s.categories();
    }

    @PostMapping
    public Category create(@RequestBody Category c) {
        return s.saveCategory(c);
    }

    @PutMapping("/{id}")
    public Category update(@PathVariable Integer id, @RequestBody Category c) {
        c.setId(id);
        return s.saveCategory(c);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Integer id) {
        s.deleteCategory(id);
        return Map.of("mensaje", "Categoría eliminada");
    }
}
