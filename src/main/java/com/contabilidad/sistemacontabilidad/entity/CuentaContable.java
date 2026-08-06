package com.contabilidad.sistemacontabilidad.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;

@Entity
@Table(name = "cuenta_contable")
public class CuentaContable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false,length=20)
    private String codigo;

    @Column(nullable=false,length=150)
    private String nombre;

    @ManyToOne
    @JoinColumn(name="tipo_cuenta_id")
    private TipoCuenta tipoCuenta;

    @ManyToOne
    @JoinColumn(name="moneda_id")
    private Moneda moneda;

    @Column(nullable=false)
    private boolean permiteTransacciones = true;

    @Column(nullable=false)
    private Integer nivel = 1;

    @ManyToOne
    @JoinColumn(name="cuenta_mayor_id")
    private CuentaContable cuentaMayor;

    @Column(nullable=false,precision=18,scale=2)
    private BigDecimal balance = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false,length=10)
    private Estado estado = Estado.ACTIVO;

    public CuentaContable(){}

    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}

    public String getCodigo(){return codigo;}
    public void setCodigo(String codigo){this.codigo=codigo;}

    public String getNombre(){return nombre;}
    public void setNombre(String nombre){this.nombre=nombre;}

    public TipoCuenta getTipoCuenta(){return tipoCuenta;}
    public void setTipoCuenta(TipoCuenta tipoCuenta){this.tipoCuenta=tipoCuenta;}

    public Moneda getMoneda(){return moneda;}
    public void setMoneda(Moneda moneda){this.moneda=moneda;}

    public boolean isPermiteTransacciones(){return permiteTransacciones;}
    public void setPermiteTransacciones(boolean permiteTransacciones){this.permiteTransacciones=permiteTransacciones;}

    public Integer getNivel(){return nivel;}
    public void setNivel(Integer nivel){this.nivel=nivel;}

    public CuentaContable getCuentaMayor(){return cuentaMayor;}
    public void setCuentaMayor(CuentaContable cuentaMayor){this.cuentaMayor=cuentaMayor;}

    public BigDecimal getBalance(){return balance;}
    public void setBalance(BigDecimal balance){this.balance=balance;}

    public Estado getEstado(){return estado;}
    public void setEstado(Estado estado){this.estado=estado;}
}