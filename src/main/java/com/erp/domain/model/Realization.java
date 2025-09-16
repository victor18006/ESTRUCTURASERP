package com.estructuras.erp.domain.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "realization")
public class Realization {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "cliente_id")
    private Long clienteId;
    
    @Column(name = "fecha")
    private LocalDate fecha;
    
    @Column(name = "estado", length = 50)
    private String estado;
    
    @Column(name = "total", precision = 15, scale = 2)
    private BigDecimal total;
    
    // Constructores
    public Realization() {}
    
    public Realization(Long clienteId, LocalDate fecha, String estado, BigDecimal total) {
        this.clienteId = clienteId;
        this.fecha = fecha;
        this.estado = estado;
        this.total = total;
    }
    
    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }
    
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
}