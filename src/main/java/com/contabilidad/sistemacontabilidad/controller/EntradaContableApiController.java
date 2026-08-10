package com.contabilidad.sistemacontabilidad.controller;

import com.contabilidad.sistemacontabilidad.dto.AsientoContableResponse;
import com.contabilidad.sistemacontabilidad.dto.EntradaContableLineaResponse;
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

@RestController
@RequestMapping("/api/entradas")
public class EntradaContableApiController {

    private final EntradaContableService entradaService;

    public EntradaContableApiController(EntradaContableService entradaService){
        this.entradaService = entradaService;
    }

    /** GET /api/entradas — consulta de las líneas ya registradas, opcionalmente filtradas por auxiliar. */
    @GetMapping
    public List<EntradaContableLineaResponse> consultar(@RequestParam(required = false) Long auxiliarId){

        return entradaService.buscarPorCriterios(null, auxiliarId, null, null, null).stream()
                .map(e -> new EntradaContableLineaResponse(
                        e.getId(),
                        e.getNumeroAsiento(),
                        e.getFecha(),
                        e.getDescripcion(),
                        e.getCuenta().getNombre(),
                        e.getAuxiliar().getNombre(),
                        e.getDebito(),
                        e.getCredito(),
                        e.getEstado().name()
                ))
                .toList();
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