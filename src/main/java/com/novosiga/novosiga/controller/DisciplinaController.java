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
import com.novosiga.novosiga.entity.Disciplina;
import com.novosiga.novosiga.entity.Professor;
import com.novosiga.novosiga.service.CursoService;
import com.novosiga.novosiga.service.DisciplinaService;
import com.novosiga.novosiga.service.ProfessorService;

@Controller
@RequestMapping("/disciplinas")
public class DisciplinaController {

    // Injeção de dependência da service de disciplinas
    @Autowired
    private DisciplinaService disciplinaService;

    // Service dos cursos
    @Autowired
    private CursoService cursoService;

    // Service dos professores
    @Autowired
    private ProfessorService professorService;


    // Método para salvar uma disciplina
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Disciplina disciplina) {
        try {
            disciplinaService.save(disciplina);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return "redirect:/disciplinas/listar";
    }


    // Método para listar todas as disciplinas
    @GetMapping("/listar")
    public String listar(Model model) {

        List<Disciplina> disciplinas = disciplinaService.findAll();

        model.addAttribute("disciplinas", disciplinas);

        return "disciplina/listarDisciplinas";
    }


    // Método para abrir o formulário para cadastro da disciplina
    @GetMapping("/criar")
    public String criarForm(Model model) {

        model.addAttribute("disciplina", new Disciplina());

        // Buscar todos os cursos
        List<Curso> cursos = cursoService.findAll();
        model.addAttribute("cursos", cursos);

        // Buscar todos os professores
        List<Professor> professores = professorService.findAll();
        model.addAttribute("professores", professores);

        return "disciplina/formularioDisciplina";
    }


    // Método para abrir o formulário com os dados da disciplina
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {

        Disciplina disciplina = disciplinaService.findById(id);

        if (disciplina == null) {
            return "redirect:/disciplinas/listar";
        }

        model.addAttribute("disciplina", disciplina);

        // Buscar todos os cursos
        List<Curso> cursos = cursoService.findAll();
        model.addAttribute("cursos", cursos);

        // Buscar todos os professores
        List<Professor> professores = professorService.findAll();
        model.addAttribute("professores", professores);

        return "disciplina/formularioDisciplina";
    }


    // Método para excluir uma disciplina pelo ID
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            disciplinaService.deleteById(id);
            redirectAttributes.addFlashAttribute("mensagem", "Disciplina excluída com sucesso.");
            redirectAttributes.addFlashAttribute("tipoMensagem", "sucesso");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensagem", "Não foi possível excluir a disciplina porque ela possui dados vinculados.");
            redirectAttributes.addFlashAttribute("tipoMensagem", "erro");
        }

        return "redirect:/disciplinas/listar";
    }

}
