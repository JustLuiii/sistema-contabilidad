package com.contabilidad.sistemacontabilidad.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class EntradaContableLineaResponse {

    private Long id;
    private Long numeroAsiento;
    private LocalDate fecha;
    private String descripcion;
    private String cuenta;
    private String auxiliar;
    private BigDecimal debito;
    private BigDecimal credito;
    private String estado;

    public EntradaContableLineaResponse() { }

    public EntradaContableLineaResponse(Long id, Long numeroAsiento, LocalDate fecha, String descripcion,
                                         String cuenta, String auxiliar, BigDecimal debito,
                                         BigDecimal credito, String estado) {
        this.id = id;
        this.numeroAsiento = numeroAsiento;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.cuenta = cuenta;
        this.auxiliar = auxiliar;
        this.debito = debito;
        this.credito = credito;
        this.estado = estado;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getNumeroAsiento() { return numeroAsiento; }
    public void setNumeroAsiento(Long numeroAsiento) { this.numeroAsiento = numeroAsiento; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getCuenta() { return cuenta; }
    public void setCuenta(String cuenta) { this.cuenta = cuenta; }

    public String getAuxiliar() { return auxiliar; }
    public void setAuxiliar(String auxiliar) { this.auxiliar = auxiliar; }

    public BigDecimal getDebito() { return debito; }
    public void setDebito(BigDecimal debito) { this.debito = debito; }

    public BigDecimal getCredito() { return credito; }
    public void setCredito(BigDecimal credito) { this.credito = credito; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

}