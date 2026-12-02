package com.techlab.controller;

import com.techlab.model.Product;
import com.techlab.service.StoreService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final StoreService s;

    public AdminController(StoreService s) {
        this.s = s;
    }

    @GetMapping("/stock-bajo")
    public List<Product> low() {
        return s.lowStock();
    }
}
