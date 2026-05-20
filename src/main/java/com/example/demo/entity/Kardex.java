package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "kardex")
public class Kardex {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codiKard;

    private Integer tipoOper;

    @ManyToOne
    @JoinColumn(name = "codiProd", nullable = false)
    private Producto producto;

    private Integer cantProd;
    private Integer saldProd;

    @Column(name = "fechaMovi", nullable = false)
    private LocalDateTime fechaMovi;

    @PrePersist
    public void prePersist() {
        this.fechaMovi = LocalDateTime.now();
    }

    public Integer getCodiKard() { return codiKard; }
    public void setCodiKard(Integer codiKard) { this.codiKard = codiKard; }

    public Integer getTipoOper() { return tipoOper; }
    public void setTipoOper(Integer tipoOper) { this.tipoOper = tipoOper; }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }

    public Integer getCodiProd() {
        return producto != null ? producto.getCodiProd() : null;
    }

    public Integer getCantProd() { return cantProd; }
    public void setCantProd(Integer cantProd) { this.cantProd = cantProd; }

    public Integer getSaldProd() { return saldProd; }
    public void setSaldProd(Integer saldProd) { this.saldProd = saldProd; }

    public LocalDateTime getFechaMovi() { return fechaMovi; }
    public void setFechaMovi(LocalDateTime fechaMovi) { this.fechaMovi = fechaMovi; }
}