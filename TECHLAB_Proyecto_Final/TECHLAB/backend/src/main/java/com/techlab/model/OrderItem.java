package com.techlab.model;

import jakarta.persistence.*;

@Entity
@Table(name = "lineas_pedido")
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne(optional = false)
    private Product producto;
    private Integer cantidad;
    private Double precioUnitario;

    public OrderItem() {
    }

    public OrderItem(Product p, Integer c) {
        producto = p;
        cantidad = c;
        precioUnitario = p.getPrecio();
    }

    public Integer getId() {
        return id;
    }

    public Product getProducto() {
        return producto;
    }

    public void setProducto(Product p) {
        producto = p;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer c) {
        cantidad = c;
    }

    public Double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(Double v) {
        precioUnitario = v;
    }

    public Double getSubtotal() {
        return precioUnitario * cantidad;
    }
}
