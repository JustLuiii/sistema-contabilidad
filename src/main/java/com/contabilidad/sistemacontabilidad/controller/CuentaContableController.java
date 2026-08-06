package com.contabilidad.sistemacontabilidad.controller;

import com.contabilidad.sistemacontabilidad.entity.CuentaContable;
import com.contabilidad.sistemacontabilidad.service.CuentaContableService;
import com.contabilidad.sistemacontabilidad.service.MonedaService;
import com.contabilidad.sistemacontabilidad.service.TipoCuentaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cuentas")
public class CuentaContableController {

    private final CuentaContableService cuentaService;
    private final TipoCuentaService tipoCuentaService;
    private final MonedaService monedaService;

    public CuentaContableController(
            CuentaContableService cuentaService,
            TipoCuentaService tipoCuentaService,
            MonedaService monedaService) {

        this.cuentaService = cuentaService;
        this.tipoCuentaService = tipoCuentaService;
        this.monedaService = monedaService;
    }

    @GetMapping
    public String listar(Model model) {

        model.addAttribute("lista", cuentaService.listar());

        return "cuentas/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {

        model.addAttribute("cuenta", new CuentaContable());
        model.addAttribute("tipos", tipoCuentaService.listar());
        model.addAttribute("monedas", monedaService.listar());
        model.addAttribute("cuentasMayores", cuentaService.listar());

        return "cuentas/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute CuentaContable cuenta) {

        cuentaService.guardar(cuenta);

        return "redirect:/cuentas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {

        model.addAttribute("cuenta", cuentaService.buscar(id));
        model.addAttribute("tipos", tipoCuentaService.listar());
        model.addAttribute("monedas", monedaService.listar());
        model.addAttribute("cuentasMayores", cuentaService.listar());

        return "cuentas/formulario";
    }

   @GetMapping("/eliminar/{id}")
public String eliminar(@PathVariable Long id){

    try{
        cuentaService.eliminar(id);
    }catch(Exception e){

    }

    return "redirect:/cuentas";

}
}
