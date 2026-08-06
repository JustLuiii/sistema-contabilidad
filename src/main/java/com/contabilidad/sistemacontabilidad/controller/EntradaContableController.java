package com.contabilidad.sistemacontabilidad.controller;

import com.contabilidad.sistemacontabilidad.entity.EntradaContable;
import com.contabilidad.sistemacontabilidad.entity.Estado;
import com.contabilidad.sistemacontabilidad.service.*;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/entradas")
public class EntradaContableController {

    private final EntradaContableService entradaService;
    private final CuentaContableService cuentaService;
    private final AuxiliarService auxiliarService;

    public EntradaContableController(
            EntradaContableService entradaService,
            CuentaContableService cuentaService,
            AuxiliarService auxiliarService){

        this.entradaService=entradaService;
        this.cuentaService=cuentaService;
        this.auxiliarService=auxiliarService;

    }

    @GetMapping
    public String listar(Model model){

        model.addAttribute("lista",entradaService.listar());

        return "entradas/lista";

    }

    @GetMapping("/nuevo")
    public String nuevo(Model model){

        model.addAttribute("entrada",new EntradaContable());

        model.addAttribute("cuentas",cuentaService.listar());

        model.addAttribute("auxiliares",auxiliarService.listar());

        return "entradas/formulario";

    }

    @PostMapping("/guardar")
public String guardar(
        @Valid @ModelAttribute("entrada") EntradaContable entrada,
        BindingResult result,
        Model model){

    if(result.hasErrors()){

        model.addAttribute("cuentas", cuentaService.listar());
        model.addAttribute("auxiliares", auxiliarService.listar());

        return "entradas/formulario";
    }

    entradaService.guardar(entrada);

    return "redirect:/entradas";
}

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id,Model model){

        model.addAttribute("entrada",entradaService.buscar(id));

        model.addAttribute("cuentas",cuentaService.listar());

        model.addAttribute("auxiliares",auxiliarService.listar());

        return "entradas/formulario";

    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id){

        entradaService.eliminar(id);

        return "redirect:/entradas";

    }

    /**
     * Consulta por criterios: permite filtrar Entradas Contables por Cuenta,
     * Auxiliar, rango de fechas y Estado.
     */
    @GetMapping("/buscar")
    public String buscar(
            @RequestParam(required = false) String cuentaId,
            @RequestParam(required = false) String auxiliarId,
            @RequestParam(required = false) String fechaDesde,
            @RequestParam(required = false) String fechaHasta,
            @RequestParam(required = false) String estado,
            Model model){

        Long cuentaIdVal = parseLong(cuentaId);
        Long auxiliarIdVal = parseLong(auxiliarId);
        LocalDate fechaDesdeVal = parseFecha(fechaDesde);
        LocalDate fechaHastaVal = parseFecha(fechaHasta);
        Estado estadoVal = parseEstado(estado);

        model.addAttribute("cuentas", cuentaService.listar());
        model.addAttribute("auxiliares", auxiliarService.listar());

        model.addAttribute("cuentaId", cuentaIdVal);
        model.addAttribute("auxiliarId", auxiliarIdVal);
        model.addAttribute("fechaDesde", fechaDesdeVal);
        model.addAttribute("fechaHasta", fechaHastaVal);
        model.addAttribute("estado", estadoVal);

        model.addAttribute("resultados",
                entradaService.buscarPorCriterios(cuentaIdVal, auxiliarIdVal, fechaDesdeVal, fechaHastaVal, estadoVal));

        return "entradas/buscar";
    }

    private Long parseLong(String valor){
        if(valor == null || valor.isBlank()) return null;
        try{
            return Long.valueOf(valor.trim());
        }catch(NumberFormatException e){
            return null;
        }
    }

    private LocalDate parseFecha(String valor){
        if(valor == null || valor.isBlank()) return null;
        try{
            return LocalDate.parse(valor.trim());
        }catch(Exception e){
            return null;
        }
    }

    private Estado parseEstado(String valor){
        if(valor == null || valor.isBlank()) return null;
        try{
            return Estado.valueOf(valor.trim().toUpperCase());
        }catch(IllegalArgumentException e){
            return null;
        }
    }

}