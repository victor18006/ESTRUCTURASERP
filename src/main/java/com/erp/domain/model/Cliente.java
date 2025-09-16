package com.estructuras.erp.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "cliente")
public class Cliente {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "nombre", length = 150, nullable = false)
    private String nombre;
    
    @Column(name = "rfc", length = 13)
    private String rfc;
    
    @Column(name = "direccion", length = 255)
    private String direccion;
    
    // Constructores
    public Cliente() {}
    
    public Cliente(String nombre, String rfc, String direccion) {
        this.nombre = nombre;
        this.rfc = rfc;
        this.direccion = direccion;
    }
    
    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getRfc() { return rfc; }
    public void setRfc(String rfc) { this.rfc = rfc; }
    
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
}