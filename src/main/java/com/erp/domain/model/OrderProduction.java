package com.estructuras.erp.domain.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "order_production")
public class OrderProduction {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "fecha_creacion", nullable = false)
    private LocalDate fechaCreacion;
    
    @Column(name = "fecha_estimada")
    private LocalDate fechaEstimada;
    
    @Column(name = "estado", length = 50)
    private String estado;
    
    @Column(name = "prioridad")
    private Integer prioridad;
    
    // Constructores
    public OrderProduction() {}
    
    public OrderProduction(LocalDate fechaCreacion, LocalDate fechaEstimada, String estado, Integer prioridad) {
        this.fechaCreacion = fechaCreacion;
        this.fechaEstimada = fechaEstimada;
        this.estado = estado;
        this.prioridad = prioridad;
    }
    
    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public LocalDate getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDate fechaCreacion) { this.fechaCreacion = fechaCreacion; }
    
    public LocalDate getFechaEstimada() { return fechaEstimada; }
    public void setFechaEstimada(LocalDate fechaEstimada) { this.fechaEstimada = fechaEstimada; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    
    public Integer getPrioridad() { return prioridad; }
    public void setPrioridad(Integer prioridad) { this.prioridad = prioridad; }
}