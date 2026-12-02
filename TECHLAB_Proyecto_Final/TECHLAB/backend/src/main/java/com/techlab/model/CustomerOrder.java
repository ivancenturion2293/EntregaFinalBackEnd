package com.techlab.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name = "pedidos")
public class CustomerOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne(optional = false)
    private Customer usuario;
    private LocalDateTime fecha = LocalDateTime.now();
    @Enumerated(EnumType.STRING)
    private OrderStatus estado = OrderStatus.PENDIENTE;
    private Double total = 0.0;
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "pedido_id")
    private List<OrderItem> lineas = new ArrayList<>();

    public CustomerOrder() {
    }

    public Integer getId() {
        return id;
    }

    public Customer getUsuario() {
        return usuario;
    }

    public void setUsuario(Customer u) {
        usuario = u;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public OrderStatus getEstado() {
        return estado;
    }

    public void setEstado(OrderStatus e) {
        estado = e;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double t) {
        total = t;
    }

    public List<OrderItem> getLineas() {
        return lineas;
    }

    public void setLineas(List<OrderItem> l) {
        lineas = l;
    }
}
