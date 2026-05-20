package com.example.demo.entity;

import jakarta.persistence.*;
@Entity
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer codiUsua;

    @Column(name = "username")
    private String logiUsua;

    @Column(name = "password")
    private String passUsua;

    // GETTERS
    public Integer getCodiUsua() { return codiUsua; }
    public String getLogiUsua() { return logiUsua; }
    public String getPassUsua() { return passUsua; }

    // SETTERS
    public void setCodiUsua(Integer codiUsua) { this.codiUsua = codiUsua; }
    public void setLogiUsua(String logiUsua) { this.logiUsua = logiUsua; }
    public void setPassUsua(String passUsua) { this.passUsua = passUsua; }
}