package com.contabilidad.sistemacontabilidad.controller;

import com.contabilidad.sistemacontabilidad.entity.TipoCuenta;
import com.contabilidad.sistemacontabilidad.service.TipoCuentaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tipos-cuenta")
public class TipoCuentaController {

    private final TipoCuentaService service;

    public TipoCuentaController(TipoCuentaService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(Model model) {

        model.addAttribute("lista", service.listar());

        return "tipos-cuenta/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {

        model.addAttribute("tipoCuenta", new TipoCuenta());

        return "tipos-cuenta/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute TipoCuenta tipoCuenta) {

        service.guardar(tipoCuenta);

        return "redirect:/tipos-cuenta";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {

        model.addAttribute("tipoCuenta", service.buscar(id));

        return "tipos-cuenta/formulario";
    }

    @GetMapping("/eliminar/{id}")
public String eliminar(@PathVariable Long id){

    try{
        service.eliminar(id);
    }catch(Exception e){
        // No hacer nada
    }

    return "redirect:/tipos-cuenta";

}

}