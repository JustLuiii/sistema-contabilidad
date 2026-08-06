package com.contabilidad.sistemacontabilidad.controller;

import com.contabilidad.sistemacontabilidad.dto.AsientoContableResponse;
import com.contabilidad.sistemacontabilidad.dto.EntradaContableRequest;
import com.contabilidad.sistemacontabilidad.dto.ErrorResponse;
import com.contabilidad.sistemacontabilidad.entity.EntradaContable;
import com.contabilidad.sistemacontabilidad.service.EntradaContableService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Servicio Web que expone este módulo de Contabilidad a los Sistemas
 * Auxiliares (ej: Nóminas, Facturación, CxC, CxP) para que registren
 * automáticamente sus Asientos Contables.
 *
 * Estructura acordada con el profesor ("Forma 2" / "Datos a Requerir WS
 * Asiento Contable"): una sola línea con la cuenta a debitar, la cuenta a
 * acreditar y el monto. Contabilidad genera automáticamente el número de
 * asiento, la fecha (fecha del sistema) y el estado — el grupo NO debe
 * enviar esos tres datos.
 *
 * Ejemplo de consumo (Nóminas registrando el pago de una quincena):
 *
 * POST /api/entradas
 * {
 *   "auxiliarId": 2,
 *   "cuentaDebitoId": 3,
 *   "cuentaCreditoId": 1,
 *   "descripcion": "Pago nómina quincena Agosto",
 *   "monto": 50000.00
 * }
 */
@RestController
@RequestMapping("/api/entradas")
public class EntradaContableApiController {

    private final EntradaContableService entradaService;

    public EntradaContableApiController(EntradaContableService entradaService){
        this.entradaService = entradaService;
    }

    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody EntradaContableRequest request,
                                        BindingResult result){

        if(result.hasErrors()){
            List<String> errores = result.getFieldErrors().stream()
                    .map(e -> e.getField() + ": " + e.getDefaultMessage())
                    .toList();
            return ResponseEntity.badRequest().body(new ErrorResponse(400, errores));
        }

        try{
            List<EntradaContable> lineas = entradaService.registrarAsientoDesdeAuxiliar(request);
            EntradaContable lineaDebito = lineas.get(0);
            EntradaContable lineaCredito = lineas.get(1);

            AsientoContableResponse response = new AsientoContableResponse(
                    lineaDebito.getNumeroAsiento(),
                    lineaDebito.getFecha(),
                    lineaDebito.getDescripcion(),
                    lineaDebito.getAuxiliar().getNombre(),
                    lineaDebito.getCuenta().getNombre(),
                    lineaCredito.getCuenta().getNombre(),
                    lineaDebito.getDebito(),
                    lineaDebito.getEstado().name(),
                    "Asiento contable registrado correctamente"
            );

            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        }catch(IllegalArgumentException e){
            return ResponseEntity.badRequest().body(new ErrorResponse(400, List.of(e.getMessage())));
        }
    }

}
