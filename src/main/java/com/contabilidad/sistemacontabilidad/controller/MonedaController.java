package com.contabilidad.sistemacontabilidad.controller;

import com.contabilidad.sistemacontabilidad.entity.Moneda;
import com.contabilidad.sistemacontabilidad.service.MonedaService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/monedas")
public class MonedaController {

    private final MonedaService service;

    public MonedaController(MonedaService service){
        this.service=service;
    }

    @GetMapping
    public String listar(Model model){

        model.addAttribute("lista",service.listar());

        return "monedas/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model){

        model.addAttribute("moneda",new Moneda());

        return "monedas/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Moneda moneda){

        service.guardar(moneda);

        return "redirect:/monedas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id,Model model){

        model.addAttribute("moneda",service.buscar(id));

        return "monedas/formulario";
    }

    @GetMapping("/eliminar/{id}")
public String eliminar(@PathVariable Long id){

    try{
        service.eliminar(id);
    }catch(Exception e){

    }

    return "redirect:/monedas";

}

    /**
     * Interfaz con el Sistema de Servicios Web Públicos: consulta la tasa
     * cambiaria vigente y actualiza todas las monedas registradas.
     */
    @PostMapping("/actualizar-tasas")
    public String actualizarTasas(RedirectAttributes redirectAttributes){

        try{
            int actualizadas = service.actualizarTasasDesdeWS();
            redirectAttributes.addFlashAttribute("mensajeExito",
                    "Tasas cambiarias actualizadas correctamente (" + actualizadas + " moneda(s)).");
        }catch(IllegalStateException e){
            redirectAttributes.addFlashAttribute("mensajeError", e.getMessage());
        }

        return "redirect:/monedas";
    }
}