package com.novosiga.novosiga.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class NovoSigaController {

    @GetMapping("/novosiga")
    public String index() {
        return "index";
    }

    @GetMapping("/")
    public String raiz() {
        return "redirect:/home";
    }
}
