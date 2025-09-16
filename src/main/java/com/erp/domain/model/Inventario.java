package com.estructuras.erp.domain.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "inventario")
public class Inventario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "producto_id")
    private Long productoId;
    
    @Column(name = "cantidad")
    private Integer cantidad;
    
    @Column(name = "ubicacion", length = 100)
    private String ubicacion;
    
    @Column(name = "lote", length = 50)
    private String lote;
    
    @Column(name = "fecha_caducidad")
    private LocalDate fechaCaducidad;
    
    // Constructores
    public Inventario() {}
    
    public Inventario(Long productoId, Integer cantidad, String ubicacion, String lote, LocalDate fechaCaducidad) {
        this.productoId = productoId;
        this.cantidad = cantidad;
        this.ubicacion = ubicacion;
        this.lote = lote;
        this.fechaCaducidad = fechaCaducidad;
    }
    
    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getProductoId() { return productoId; }
    public void setProductoId(Long productoId) { this.productoId = productoId; }
    
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
    
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    
    public String getLote() { return lote; }
    public void setLote(String lote) { this.lote = lote; }
    
    public LocalDate getFechaCaducidad() { return fechaCaducidad; }
    public void setFechaCaducidad(LocalDate fechaCaducidad) { this.fechaCaducidad = fechaCaducidad; }
}