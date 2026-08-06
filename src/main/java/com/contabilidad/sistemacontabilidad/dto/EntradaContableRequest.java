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

    @NotNull(message = "El identificador del auxiliar origen es obligatorio")
    private Long auxiliarId;

    @NotNull(message = "La cuenta a debitar (cuentaDebitoId) es obligatoria")
    private Long cuentaDebitoId;

    @NotNull(message = "La cuenta a acreditar (cuentaCreditoId) es obligatoria")
    private Long cuentaCreditoId;

    private String descripcion;

    @NotNull(message = "El monto del asiento es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El monto debe ser mayor que cero")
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
