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

import com.novosiga.novosiga.entity.Curso;
import com.novosiga.novosiga.service.CursoService;

@Controller
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    // Listar cursos
    @GetMapping("/listar")
    public String listar(Model model) {

        List<Curso> cursos = cursoService.findAll();

        model.addAttribute("cursos", cursos);

        return "curso/listarCursos";
    }

    // Abrir formulário para criar curso
    @GetMapping("/criar")
    public String criarForm(Model model) {

        model.addAttribute("curso", new Curso());

        return "curso/formularioCurso";
    }

    // Salvar curso
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Curso curso) {

        cursoService.save(curso);

        return "redirect:/cursos/listar";
    }

    // Abrir formulário para editar
    @GetMapping("/editar/{id}")
    public String editar(
            @PathVariable Integer id,
            Model model) {

        Curso curso = cursoService.findById(id);

        if (curso == null) {
            return "redirect:/cursos/listar";
        }

        model.addAttribute("curso", curso);

        return "curso/formularioCurso";
    }

    // Excluir curso
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            cursoService.deleteById(id);
            redirectAttributes.addFlashAttribute("mensagem", "Curso excluído com sucesso.");
            redirectAttributes.addFlashAttribute("tipoMensagem", "sucesso");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensagem", "Não foi possível excluir o curso porque existem alunos ou disciplinas vinculados a ele.");
            redirectAttributes.addFlashAttribute("tipoMensagem", "erro");
        }

        return "redirect:/cursos/listar";
    }
}
