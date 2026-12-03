package com.tfg.joinme.controller;

import com.tfg.joinme.dto.RegistroForm;
import com.tfg.joinme.model.Usuario;
import com.tfg.joinme.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Objects;

@Controller
@RequestMapping("/registro")
public class RegistroController {

    private final UsuarioService usuarioService;
    private Object resultado;

    public RegistroController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String mostrarFormulario (Model model) {
        model.addAttribute("registroForm", new RegistroForm());
        return "registro";
    }

    @PostMapping
    public String registrar (@Valid @ModelAttribute RegistroForm registroForm, BindingResult result){
        if(!Objects.equals(registroForm.getPassword(), registroForm.getConfirmpassword())){
            result.rejectValue("confirmarPassword", "passWord.noCoinicide",
                    "Las contraseñas no coinciden");
        }

        if(registroForm.getEmail() != null && usuarioService.existeEmail(registroForm.getEmail())){
            result.rejectValue("email", "email.duplicado", "El email ya está en uso");
        }

        if(result.hasErrors()){
            return "registro";
        }

        usuarioService.registrar(registroForm);
        return "redirect:/login?registrado";
    }


}
