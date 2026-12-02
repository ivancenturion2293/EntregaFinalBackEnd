package com.techlab.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "productos")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotBlank
    private String nombre;
    @Column(length = 1200)
    private String descripcion;
    @NotNull
    @DecimalMin("0.01")
    private Double precio;
    @ManyToOne
    private Category categoria;
    private String imagen;
    @NotNull
    @Min(0)
    private Integer stock;
    private Integer stockMinimo = 5;

    public Product() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer v) {
        id = v;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String v) {
        nombre = v;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String v) {
        descripcion = v;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double v) {
        precio = v;
    }

    public Category getCategoria() {
        return categoria;
    }

    public void setCategoria(Category v) {
        categoria = v;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String v) {
        imagen = v;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer v) {
        stock = v;
    }

    public Integer getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(Integer v) {
        stockMinimo = v;
    }
}
