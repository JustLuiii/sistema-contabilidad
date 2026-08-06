package com.contabilidad.sistemacontabilidad.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Representa la respuesta del Servicio Web Público de Tasa Cambiaria
 * (https://open.er-api.com/v6/latest/{BASE}), que no requiere llave de acceso.
 *
 * Ejemplo de respuesta:
 * {
 *   "result": "success",
 *   "base_code": "USD",
 *   "rates": { "DOP": 59.51, "EUR": 0.92, "USD": 1, ... }
 * }
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TasaCambiariaWsResponse {

    private String result;

    private String base_code;

    private Map<String, BigDecimal> rates;

    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }

    public String getBase_code() { return base_code; }
    public void setBase_code(String base_code) { this.base_code = base_code; }

    public Map<String, BigDecimal> getRates() { return rates; }
    public void setRates(Map<String, BigDecimal> rates) { this.rates = rates; }

}
