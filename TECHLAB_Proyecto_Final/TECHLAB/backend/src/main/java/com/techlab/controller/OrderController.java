package com.techlab.controller;

import com.techlab.model.*;
import com.techlab.service.StoreService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/pedidos")
public class OrderController {
    private final StoreService s;

    public OrderController(StoreService s) {
        this.s = s;
    }

    @GetMapping
    public List<CustomerOrder> all() {
        return s.orders();
    }

    @PostMapping
    public CustomerOrder create(@RequestBody OrderRequest r) {
        return s.createOrder(r.usuarioId(), r.productos());
    }

    @PatchMapping("/{id}/estado")
    public CustomerOrder status(@PathVariable Integer id, @RequestBody StatusRequest r) {
        return s.updateStatus(id, r.estado());
    }

    public record OrderRequest(Integer usuarioId, Map<Integer, Integer> productos) {
    }

    public record StatusRequest(OrderStatus estado) {
    }
}
