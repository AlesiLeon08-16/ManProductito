package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "kardex")
public class Kardex {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codiKard;
    private Integer tipoOper;
    private Integer codiProd;
    private Integer cantProd;
    private Integer saldProd;

    public Integer getCodiKard() { return codiKard; }
    public void setCodiKard(Integer codiKard) { this.codiKard = codiKard; }
    public Integer getTipoOper() { return tipoOper; }
    public void setTipoOper(Integer tipoOper) { this.tipoOper = tipoOper; }
    public Integer getCodiProd() { return codiProd; }
    public void setCodiProd(Integer codiProd) { this.codiProd = codiProd; }
    public Integer getCantProd() { return cantProd; }
    public void setCantProd(Integer cantProd) { this.cantProd = cantProd; }
    public Integer getSaldProd() { return saldProd; }
    public void setSaldProd(Integer saldProd) { this.saldProd = saldProd; }
}