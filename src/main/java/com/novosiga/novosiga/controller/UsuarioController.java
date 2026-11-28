package com.novosiga.novosiga.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.novosiga.novosiga.entity.Usuario;
import com.novosiga.novosiga.service.UsuarioService;



@Controller
@RequestMapping("/usuarios")
public class UsuarioController {
    
    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "usuario/formularioUsuario";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Usuario usuario) {
        // O formulário exibe o CPF com máscara, mas o banco armazena 11 dígitos.
        if (usuario.getCpfUsuario() != null) {
            usuario.setCpfUsuario(usuario.getCpfUsuario().replaceAll("\\D", ""));
        }
        usuarioService.save(usuario);
        return "redirect:/login";
    }
    
    
}
