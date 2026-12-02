package com.techlab.controller;

import com.techlab.model.Customer;
import com.techlab.model.CustomerOrder;
import com.techlab.service.StoreService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/usuarios")
public class CustomerController {
    private final StoreService s;

    public CustomerController(StoreService s) {
        this.s = s;
    }

    @GetMapping
    public List<Customer> all() {
        return s.customers();
    }

    @PostMapping
    public Customer create(@RequestBody Customer c) {
        return s.saveCustomer(c);
    }

    @GetMapping("/{id}")
    public Customer one(@PathVariable Integer id) {
        return s.customer(id);
    }

    @GetMapping("/{id}/pedidos")
    public List<CustomerOrder> history(@PathVariable Integer id) {
        return s.ordersByUser(id);
    }
}
