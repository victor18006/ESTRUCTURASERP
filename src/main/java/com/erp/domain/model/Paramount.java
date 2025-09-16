package com.estructuras.erp.domain.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "paramount")
public class Paramount {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "uuid", length = 36, unique = true)
    private String uuid;
    
    @Column(name = "serie", length = 25)
    private String serie;
    
    @Column(name = "folio", length = 40)
    private String folio;
    
    @Column(name = "fecha")
    private LocalDate fecha;
    
    @Column(name = "total", precision = 15, scale = 2)
    private BigDecimal total;
    
    @Column(name = "estado_sat", length = 50)
    private String estadoSat;
    
    // Constructores
    public Paramount() {}
    
    public Paramount(String uuid, String serie, String folio, LocalDate fecha, BigDecimal total, String estadoSat) {
        this.uuid = uuid;
        this.serie = serie;
        this.folio = folio;
        this.fecha = fecha;
        this.total = total;
        this.estadoSat = estadoSat;
    }
    
    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
    
    public String getSerie() { return serie; }
    public void setSerie(String serie) { this.serie = serie; }
    
    public String getFolio() { return folio; }
    public void setFolio(String folio) { this.folio = folio; }
    
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
    
    public String getEstadoSat() { return estadoSat; }
    public void setEstadoSat(String estadoSat) { this.estadoSat = estadoSat; }
}