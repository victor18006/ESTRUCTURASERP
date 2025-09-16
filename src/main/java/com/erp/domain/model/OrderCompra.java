package com.estructuras.erp.domain.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "order_compra")
public class OrderCompra {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "proveedor_id")
    private Long proveedorId;
    
    @Column(name = "fecha")
    private LocalDate fecha;
    
    @Column(name = "estado", length = 50)
    private String estado;
    
    @Column(name = "total", precision = 15, scale = 2)
    private BigDecimal total;
    
    // Constructores
    public OrderCompra() {}
    
    public OrderCompra(Long proveedorId, LocalDate fecha, String estado, BigDecimal total) {
        this.proveedorId = proveedorId;
        this.fecha = fecha;
        this.estado = estado;
        this.total = total;
    }
    
    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getProveedorId() { return proveedorId; }
    public void setProveedorId(Long proveedorId) { this.proveedorId = proveedorId; }
    
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
}