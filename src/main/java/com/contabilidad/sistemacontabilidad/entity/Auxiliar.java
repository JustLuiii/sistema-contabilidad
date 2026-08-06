package com.contabilidad.sistemacontabilidad.entity;

import jakarta.persistence.*;

@Entity
@Table(name="auxiliar")
public class Auxiliar {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false,length=100)
    private String nombre;

    @Column(nullable=false,length=200)
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false,length=10)
    private Estado estado = Estado.ACTIVO;

    public Auxiliar(){}

    public Long getId(){ return id; }
    public void setId(Long id){ this.id=id; }

    public String getNombre(){ return nombre; }
    public void setNombre(String nombre){ this.nombre=nombre; }

    public String getDescripcion(){ return descripcion; }
    public void setDescripcion(String descripcion){ this.descripcion=descripcion; }

    public Estado getEstado(){ return estado; }
    public void setEstado(Estado estado){ this.estado=estado; }

}