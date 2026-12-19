package com.tfg.joinme.controller;

import com.tfg.joinme.model.Viaje;
import com.tfg.joinme.repository.ViajeRepository;
import com.tfg.joinme.service.ViajeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;
import java.util.List;


import java.util.List;

@Controller
public class InicioController {

    private final ViajeService viajeService;

    public InicioController(ViajeService viajeService){
        this.viajeService = viajeService;
    }


    @GetMapping("/")
    public String inicio(Model model, Principal principal){
        model.addAttribute("nombreApp", "JoinMe");
        model.addAttribute("viajes", viajeService.misViajes(principal.getName()));

        return "index";
    }


}
