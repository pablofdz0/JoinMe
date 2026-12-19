package com.tfg.joinme.controller;

import com.tfg.joinme.dto.ViajeForm;
import com.tfg.joinme.service.ViajeService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
@RequestMapping("/viajes")
public class ViajeController {

    private final ViajeService viajeService;


    public ViajeController(ViajeService viajeService){
        this.viajeService = viajeService;
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model){
        model.addAttribute("viajeForm", new ViajeForm());
        return "viajes/nuevo";
    }

    @PostMapping
    public String crear(@Valid @ModelAttribute ViajeForm viajeForm, BindingResult resultado, Principal principal){
        if(viajeForm.getFechaInicio() != null && viajeForm.getFechaFin() != null &
            viajeForm.getFechaFin().isBefore(viajeForm.getFechaInicio())){
            resultado.rejectValue("fechaFin", "fechas.invalidas",
                    "La fecha de fin no puede ser antes que la de inicio");
        }

        if(resultado.hasErrors()){
            return "viajes/nuevo";
        }

        viajeService.crear(viajeForm, principal.getName());
        return "redirect:/";
    }

}
