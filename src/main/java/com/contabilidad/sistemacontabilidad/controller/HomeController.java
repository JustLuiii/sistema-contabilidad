package com.contabilidad.sistemacontabilidad.controller;

import com.contabilidad.sistemacontabilidad.entity.Estado;
import com.contabilidad.sistemacontabilidad.service.AuxiliarService;
import com.contabilidad.sistemacontabilidad.service.CuentaContableService;
import com.contabilidad.sistemacontabilidad.service.EntradaContableService;
import com.contabilidad.sistemacontabilidad.service.MonedaService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final CuentaContableService cuentaService;
    private final MonedaService monedaService;
    private final AuxiliarService auxiliarService;
    private final EntradaContableService entradaService;

    public HomeController(CuentaContableService cuentaService, MonedaService monedaService,
                           AuxiliarService auxiliarService, EntradaContableService entradaService){
        this.cuentaService = cuentaService;
        this.monedaService = monedaService;
        this.auxiliarService = auxiliarService;
        this.entradaService = entradaService;
    }

    @GetMapping("/")
    public String inicio(Model model) {

        long cuentasActivas = cuentaService.listar().stream()
                .filter(c -> c.getEstado() == Estado.ACTIVO).count();

        long monedas = monedaService.listar().size();

        long auxiliaresActivos = auxiliarService.listar().stream()
                .filter(a -> a.getEstado() == Estado.ACTIVO).count();

        long asientosRegistrados = entradaService.listar().stream()
                .map(e -> e.getNumeroAsiento() != null ? e.getNumeroAsiento() : e.getId())
                .distinct().count();

        model.addAttribute("cuentasActivas", cuentasActivas);
        model.addAttribute("monedas", monedas);
        model.addAttribute("auxiliaresActivos", auxiliaresActivos);
        model.addAttribute("asientosRegistrados", asientosRegistrados);

        return "index";

    }

}