package com.contabilidad.sistemacontabilidad.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name="entrada_contable")
public class EntradaContable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Identificador del Asiento Contable (Forma 2 del profesor): agrupa las
     * dos líneas (débito y crédito) que se generan automáticamente a partir
     * de una sola petición del WS. Nulo para entradas capturadas manualmente
     * antes de este cambio.
     */
    private Long numeroAsiento;

    private LocalDate fecha;

    private String descripcion;

    @ManyToOne
    @JoinColumn(name="cuenta_id")
    private CuentaContable cuenta;

    @ManyToOne
    @JoinColumn(name="auxiliar_id")
    private Auxiliar auxiliar;

    private BigDecimal debito;

    private BigDecimal credito;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false,length=10)
    private Estado estado = Estado.ACTIVO;

    public EntradaContable(){}

    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}

    public Long getNumeroAsiento(){return numeroAsiento;}
    public void setNumeroAsiento(Long numeroAsiento){this.numeroAsiento=numeroAsiento;}

    public LocalDate getFecha(){return fecha;}
    public void setFecha(LocalDate fecha){this.fecha=fecha;}

    public String getDescripcion(){return descripcion;}
    public void setDescripcion(String descripcion){this.descripcion=descripcion;}

    public CuentaContable getCuenta(){return cuenta;}
    public void setCuenta(CuentaContable cuenta){this.cuenta=cuenta;}

    public Auxiliar getAuxiliar(){return auxiliar;}
    public void setAuxiliar(Auxiliar auxiliar){this.auxiliar=auxiliar;}

    public BigDecimal getDebito(){return debito;}
    public void setDebito(BigDecimal debito){this.debito=debito;}

    public BigDecimal getCredito(){return credito;}
    public void setCredito(BigDecimal credito){this.credito=credito;}

    public Estado getEstado(){return estado;}
    public void setEstado(Estado estado){this.estado=estado;}

}