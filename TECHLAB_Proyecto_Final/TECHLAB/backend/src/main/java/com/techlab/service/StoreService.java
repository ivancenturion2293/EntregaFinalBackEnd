package com.techlab.service;

import com.techlab.model.*;
import com.techlab.repository.*;
import com.techlab.exception.StockInsuficienteException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
public class StoreService {
    private final ProductRepository products;
    private final CategoryRepository categories;
    private final CustomerRepository customers;
    private final OrderRepository orders;

    public StoreService(ProductRepository p, CategoryRepository c, CustomerRepository u, OrderRepository o) {
        products = p;
        categories = c;
        customers = u;
        orders = o;
    }

    public List<Product> products() {
        return products.findAll();
    }

    public Product product(Integer id) {
        return products.findById(id).orElseThrow(() -> new RuntimeException("No existe el producto ID " + id));
    }

    public Product saveProduct(Product p) {
        if (p.getCategoria() != null && p.getCategoria().getId() != null)
            p.setCategoria(categories.findById(p.getCategoria().getId())
                    .orElseThrow(() -> new RuntimeException("Categoría inexistente")));
        return products.save(p);
    }

    public void deleteProduct(Integer id) {
        products.delete(product(id));
    }

    public List<Category> categories() {
        return categories.findAll();
    }

    public Category saveCategory(Category c) {
        return categories.save(c);
    }

    public void deleteCategory(Integer id) {
        categories.deleteById(id);
    }

    public List<Customer> customers() {
        return customers.findAll();
    }

    public Customer saveCustomer(Customer c) {
        return customers.save(c);
    }

    public Customer customer(Integer id) {
        return customers.findById(id).orElseThrow(() -> new RuntimeException("Usuario inexistente"));
    }

    public List<CustomerOrder> orders() {
        return orders.findAll();
    }

    public List<CustomerOrder> ordersByUser(Integer id) {
        return orders.findByUsuarioIdOrderByFechaDesc(id);
    }

    @Transactional
    public CustomerOrder createOrder(Integer userId, Map<Integer, Integer> items) {
        if (items == null || items.isEmpty())
            throw new RuntimeException("El pedido no contiene productos");
        CustomerOrder order = new CustomerOrder();
        order.setUsuario(customer(userId));
        double total = 0;
        for (var entry : items.entrySet()) {
            int qty = entry.getValue() == null ? 0 : entry.getValue();
            if (qty <= 0)
                throw new RuntimeException("La cantidad debe ser mayor a cero");
            Product p = product(entry.getKey());
            if (p.getStock() < qty)
                throw new StockInsuficienteException(
                        "Stock insuficiente para " + p.getNombre() + ". Disponible: " + p.getStock());
            order.getLineas().add(new OrderItem(p, qty));
            total += p.getPrecio() * qty;
        }
        order.setTotal(total);
        return orders.save(order);
    }

    @Transactional
    public CustomerOrder updateStatus(Integer id, OrderStatus status) {
        CustomerOrder o = orders.findById(id).orElseThrow(() -> new RuntimeException("Pedido inexistente"));
        if (o.getEstado() == OrderStatus.CANCELADO)
            throw new RuntimeException("El pedido está cancelado");
        if (status == OrderStatus.CONFIRMADO && o.getEstado() == OrderStatus.PENDIENTE) {
            for (OrderItem i : o.getLineas()) {
                Product p = product(i.getProducto().getId());
                if (p.getStock() < i.getCantidad())
                    throw new StockInsuficienteException("Stock insuficiente para " + p.getNombre());
                p.setStock(p.getStock() - i.getCantidad());
                products.save(p);
            }
        }
        if (status == OrderStatus.CANCELADO
                && (o.getEstado() == OrderStatus.CONFIRMADO || o.getEstado() == OrderStatus.ENVIADO)) {
            for (OrderItem i : o.getLineas()) {
                Product p = product(i.getProducto().getId());
                p.setStock(p.getStock() + i.getCantidad());
                products.save(p);
            }
        }
        o.setEstado(status);
        return orders.save(o);
    }

    public List<Product> lowStock() {
        return products.findAll().stream().filter(p -> p.getStock() <= p.getStockMinimo()).toList();
    }
}
