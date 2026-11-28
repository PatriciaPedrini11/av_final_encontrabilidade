package com.novosiga.novosiga.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.novosiga.novosiga.security.UserDetailsImpl;

@ControllerAdvice
public class UsuarioLogadoControllerAdvice {

    @ModelAttribute("nomeUsuarioLogado")
    public String nomeUsuarioLogado(Authentication authentication) {
        if (authentication != null && authentication.getPrincipal() instanceof UserDetailsImpl usuario) {
            return usuario.getNomeUsuario();
        }
        return null;
    }
}
