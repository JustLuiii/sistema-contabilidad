package com.contabilidad.sistemacontabilidad.controller;

import com.contabilidad.sistemacontabilidad.dto.AuxiliarResponse;
import com.contabilidad.sistemacontabilidad.dto.CuentaContableResponse;
import com.contabilidad.sistemacontabilidad.service.AuxiliarService;
import com.contabilidad.sistemacontabilidad.service.CuentaContableService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * WS de solo lectura para que los Sistemas Auxiliares consulten, de forma
 * programática, los identificadores (id) que deben usar en
 * POST /api/entradas (cuentaDebitoId, cuentaCreditoId, auxiliarId) sin tener
 * que revisar las pantallas web manualmente.
 */
@RestController
@RequestMapping("/api")
public class CatalogoApiController {

    private final CuentaContableService cuentaService;
    private final AuxiliarService auxiliarService;

    public CatalogoApiController(CuentaContableService cuentaService, AuxiliarService auxiliarService){
        this.cuentaService = cuentaService;
        this.auxiliarService = auxiliarService;
    }

    /** GET /api/cuentas — catálogo de cuentas contables (para cuentaDebitoId / cuentaCreditoId). */
    @GetMapping("/cuentas")
    public List<CuentaContableResponse> listarCuentas(){

        return cuentaService.listar().stream()
                .map(c -> new CuentaContableResponse(
                        c.getId(),
                        c.getCodigo(),
                        c.getNombre(),
                        c.isPermiteTransacciones(),
                        c.getEstado().name()
                ))
                .toList();
    }

    /** GET /api/auxiliares — catálogo de auxiliares (para auxiliarId). */
    @GetMapping("/auxiliares")
    public List<AuxiliarResponse> listarAuxiliares(){

        return auxiliarService.listar().stream()
                .map(a -> new AuxiliarResponse(
                        a.getId(),
                        a.getNombre(),
                        a.getDescripcion(),
                        a.getEstado().name()
                ))
                .toList();
    }

}
