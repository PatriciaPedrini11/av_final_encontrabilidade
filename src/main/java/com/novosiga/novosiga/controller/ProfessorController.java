package com.novosiga.novosiga.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.novosiga.novosiga.entity.Professor;
import com.novosiga.novosiga.service.ProfessorService;

@Controller
@RequestMapping("/professores")
public class ProfessorController {

    // Injeção de dependência da service de professores
    @Autowired
    private ProfessorService professorService;

    // Método para salvar um professor
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Professor professor) {
        try {
            professorService.save(professor);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/professores/listar";
    }

    // Método para listar todos os professores
    @GetMapping("/listar")
    public String listar(Model model) {

        List<Professor> professores = professorService.findAll();

        model.addAttribute("professores", professores);

        return "professor/listarProfessores";
    }

    // Método para abrir o formulário para cadastro do professor
    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("professor", new Professor());
        return "professor/formularioProfessor";
    }

    // Método para abrir o formulário com os dados do professor
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        Professor professor = professorService.findById(id);

        if (professor == null) {
            return "redirect:/professores/listar";
        }

        model.addAttribute("professor", professor);
        return "professor/formularioProfessor";
    }

    // Método para excluir um professor pelo ID
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            professorService.deleteById(id);
            redirectAttributes.addFlashAttribute("mensagem", "Professor excluído com sucesso.");
            redirectAttributes.addFlashAttribute("tipoMensagem", "sucesso");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensagem", "Não foi possível excluir o professor porque existem disciplinas vinculadas a ele.");
            redirectAttributes.addFlashAttribute("tipoMensagem", "erro");
        }
        return "redirect:/professores/listar";
    }

}
