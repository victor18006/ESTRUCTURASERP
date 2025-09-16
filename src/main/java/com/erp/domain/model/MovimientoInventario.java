package com.estructuras.erp.domain.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "movimiento_inventario")
public class MovimientoInventario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "producto_id")
    private Long productoId;
    
    @Column(name = "cantidad")
    private Integer cantidad;
    
    @Column(name = "tipo", length = 20)
    private String tipo;
    
    @Column(name = "motivo", length = 200)
    private String motivo;
    
    @Column(name = "fecha")
    private LocalDateTime fecha;
    
    // Constructores
    public MovimientoInventario() {}
    
    public MovimientoInventario(Long productoId, Integer cantidad, String tipo, String motivo, LocalDateTime fecha) {
        this.productoId = productoId;
        this.cantidad = cantidad;
        this.tipo = tipo;
        this.motivo = motivo;
        this.fecha = fecha;
    }
    
    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getProductoId() { return productoId; }
    public void setProductoId(Long productoId) { this.productoId = productoId; }
    
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
    
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    
    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
    
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
}