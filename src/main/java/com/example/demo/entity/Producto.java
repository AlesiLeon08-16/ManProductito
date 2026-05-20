package com.example.demo.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "producto")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codiProd;

    private String nombProd;

    @Column(precision = 10, scale = 2)
    private BigDecimal precProd;   // ← CAMBIO: Double → BigDecimal

    public Integer getCodiProd() { return codiProd; }
    public void setCodiProd(Integer codiProd) { this.codiProd = codiProd; }

    public String getNombProd() { return nombProd; }
    public void setNombProd(String nombProd) { this.nombProd = nombProd; }

    public BigDecimal getPrecProd() { return precProd; }
    public void setPrecProd(BigDecimal precProd) { this.precProd = precProd; }
}