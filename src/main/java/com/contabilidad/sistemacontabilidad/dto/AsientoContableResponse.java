package com.contabilidad.sistemacontabilidad.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class AsientoContableResponse {

    private Long numeroAsiento;
    private LocalDate fecha;
    private String descripcion;
    private String auxiliar;
    private String cuentaDebito;
    private String cuentaCredito;
    private BigDecimal monto;
    private String estado;
    private String mensaje;

    public AsientoContableResponse() { }

    public AsientoContableResponse(Long numeroAsiento, LocalDate fecha, String descripcion, String auxiliar,
                                    String cuentaDebito, String cuentaCredito, BigDecimal monto,
                                    String estado, String mensaje) {
        this.numeroAsiento = numeroAsiento;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.auxiliar = auxiliar;
        this.cuentaDebito = cuentaDebito;
        this.cuentaCredito = cuentaCredito;
        this.monto = monto;
        this.estado = estado;
        this.mensaje = mensaje;
    }

    public Long getNumeroAsiento() { return numeroAsiento; }
    public void setNumeroAsiento(Long numeroAsiento) { this.numeroAsiento = numeroAsiento; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getAuxiliar() { return auxiliar; }
    public void setAuxiliar(String auxiliar) { this.auxiliar = auxiliar; }

    public String getCuentaDebito() { return cuentaDebito; }
    public void setCuentaDebito(String cuentaDebito) { this.cuentaDebito = cuentaDebito; }

    public String getCuentaCredito() { return cuentaCredito; }
    public void setCuentaCredito(String cuentaCredito) { this.cuentaCredito = cuentaCredito; }

    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal monto) { this.monto = monto; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

}
