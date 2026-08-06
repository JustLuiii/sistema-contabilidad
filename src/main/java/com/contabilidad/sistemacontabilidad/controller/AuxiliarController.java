package com.contabilidad.sistemacontabilidad.controller;

import com.contabilidad.sistemacontabilidad.entity.Auxiliar;
import com.contabilidad.sistemacontabilidad.service.AuxiliarService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auxiliares")
public class AuxiliarController {

    private final AuxiliarService service;

    public AuxiliarController(AuxiliarService service){
        this.service=service;
    }

    @GetMapping
    public String listar(Model model){

        model.addAttribute("lista",service.listar());

        return "auxiliares/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model){

        model.addAttribute("auxiliar",new Auxiliar());

        return "auxiliares/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Auxiliar auxiliar){

        service.guardar(auxiliar);

        return "redirect:/auxiliares";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id,Model model){

        model.addAttribute("auxiliar",service.buscar(id));

        return "auxiliares/formulario";
    }

    @GetMapping("/eliminar/{id}")
public String eliminar(@PathVariable Long id){

    try{
        service.eliminar(id);
    }catch(Exception e){

    }

    return "redirect:/auxiliares";

}

}