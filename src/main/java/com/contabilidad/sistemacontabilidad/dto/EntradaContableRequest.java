package com.contabilidad.sistemacontabilidad.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * Datos que un Sistema Auxiliar (ej: Nóminas, Facturación) envía vía WS para
 * registrar automáticamente un Asiento Contable en este sistema.
 *
 * Estructura acordada con el profesor ("Forma 2" / "Datos a Requerir WS
 * Asiento Contable"): una sola línea con la cuenta a debitar, la cuenta a
 * acreditar y el monto (el mismo para ambas). Contabilidad genera
 * automáticamente: el Identificador del Asiento, la Fecha (fecha del
 * sistema) y el Estado — el grupo NO debe enviar esos tres datos.
 */
public class EntradaContableRequest {

    @NotNull(message = "The source subsidiary system ID is required")
    private Long auxiliarId;

    @NotNull(message = "The debit account (cuentaDebitoId) is required")
    private Long cuentaDebitoId;

    @NotNull(message = "The credit account (cuentaCreditoId) is required")
    private Long cuentaCreditoId;

    private String descripcion;

    @NotNull(message = "The entry amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "The amount must be greater than zero")
    private BigDecimal monto;

    public Long getAuxiliarId() { return auxiliarId; }
    public void setAuxiliarId(Long auxiliarId) { this.auxiliarId = auxiliarId; }

    public Long getCuentaDebitoId() { return cuentaDebitoId; }
    public void setCuentaDebitoId(Long cuentaDebitoId) { this.cuentaDebitoId = cuentaDebitoId; }

    public Long getCuentaCreditoId() { return cuentaCreditoId; }
    public void setCuentaCreditoId(Long cuentaCreditoId) { this.cuentaCreditoId = cuentaCreditoId; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal monto) { this.monto = monto; }

}
