package com.contabilidad.sistemacontabilidad.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;

@Entity
@Table(name="moneda")
public class Moneda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false,length=80)
    private String nombre;

    @Column(nullable=false,length=10)
    private String simbolo;

    @Column(nullable=true,length=3)
    private String codigoIso;

    @Column(nullable=false,precision=15,scale=4)
    private BigDecimal ultimaTasaCambiaria = BigDecimal.ONE;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false,length=10)
    private Estado estado = Estado.ACTIVO;

    public Moneda(){}

    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}

    public String getNombre(){return nombre;}
    public void setNombre(String nombre){this.nombre=nombre;}

    public String getSimbolo(){return simbolo;}
    public void setSimbolo(String simbolo){this.simbolo=simbolo;}

    public String getCodigoIso(){return codigoIso;}
    public void setCodigoIso(String codigoIso){this.codigoIso=codigoIso;}

    public BigDecimal getUltimaTasaCambiaria(){return ultimaTasaCambiaria;}
    public void setUltimaTasaCambiaria(BigDecimal ultimaTasaCambiaria){this.ultimaTasaCambiaria=ultimaTasaCambiaria;}

    public Estado getEstado(){return estado;}
    public void setEstado(Estado estado){this.estado=estado;}
}