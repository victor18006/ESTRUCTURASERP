package com.estructuras.erp.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuario")
public class Usuario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;
    
    @Column(name = "email", length = 150, unique = true, nullable = false)
    private String email;
    
    @Column(name = "rol", length = 50)
    private String rol;
    
    @Column(name = "mfa_habilitado")
    private Boolean mfaHabilitado;
    
    // Constructores
    public Usuario() {}
    
    public Usuario(String nombre, String email, String rol, Boolean mfaHabilitado) {
        this.nombre = nombre;
        this.email = email;
        this.rol = rol;
        this.mfaHabilitado = mfaHabilitado;
    }
    
    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
    
    public Boolean getMfaHabilitado() { return mfaHabilitado; }
    public void setMfaHabilitado(Boolean mfaHabilitado) { this.mfaHabilitado = mfaHabilitado; }
}