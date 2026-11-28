package com.novosiga.novosiga.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.novosiga.novosiga.dto.AlunoCursoDTO;
import com.novosiga.novosiga.entity.Aluno;
import com.novosiga.novosiga.entity.Curso;
import com.novosiga.novosiga.service.AlunoService;
import com.novosiga.novosiga.service.CursoService;


@Controller
@RequestMapping("/alunos")
public class AlunoController {

    // Injeção de dependência da service de alunos
    @Autowired
    private AlunoService alunoService;

    @Autowired
    private CursoService cursoService;

    // Método para salvar um aluno
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Aluno aluno, @RequestParam("foto") MultipartFile foto) {
        try {
            if (!foto.isEmpty()) {
                aluno.setFotoAluno(foto.getBytes());
                aluno.setTipoFoto(foto.getContentType());
            }else if(aluno.getIdAluno() != null){
                Aluno alunoExistente = alunoService.findById(aluno.getIdAluno());
                if(alunoExistente != null){
                    aluno.setFotoAluno(alunoExistente.getFotoAluno());
                    aluno.setTipoFoto(alunoExistente.getTipoFoto());
                }
            }
            alunoService.save(aluno);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/alunos/listar";
    }

    private String somenteNumeros(String valor) {
        return valor == null ? "" : valor.replaceAll("\\D", "");
    }

    // Método para listar todos os alunos
    @GetMapping("/listar")
    public String listar(Model model) {

        List<Aluno> alunos = alunoService.findAll();

        model.addAttribute("alunos", alunos);

        return "aluno/listarAlunos";
    }

    // Método para abrir o formulário para cadastro do aluno
    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("aluno", new Aluno());
        List<Curso> cursos = cursoService.findAll();
        model.addAttribute("cursos", cursos);
        return "aluno/formularioAluno";
    }

    // Método para abrir o formulário com os dados do aluno
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        Aluno aluno = alunoService.findById(id);
        if (aluno == null) {
            return "redirect:/alunos/listar";
        }
        model.addAttribute("aluno", aluno);
        List<Curso> cursos = cursoService.findAll();
        model.addAttribute("cursos", cursos);
        return "aluno/formularioAluno";
    }

    // Método para excluir um aluno pelo ID
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            alunoService.deleteById(id);
            redirectAttributes.addFlashAttribute("mensagem", "Aluno excluído com sucesso.");
            redirectAttributes.addFlashAttribute("tipoMensagem", "sucesso");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensagem", "Não foi possível excluir o aluno porque ele possui dados vinculados.");
            redirectAttributes.addFlashAttribute("tipoMensagem", "erro");
        }
        return "redirect:/alunos/listar";
    }

    @GetMapping("/foto/{id}")
    public ResponseEntity<byte[]> foto(@PathVariable Integer id) {
        Aluno aluno = alunoService.findById(id);
        if (aluno == null || aluno.getFotoAluno() == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
            .contentType(MediaType.parseMediaType(aluno.getTipoFoto()))
            .body(aluno.getFotoAluno());
    }

    @GetMapping("/alunos-por-curso")
    public String listarAlunosPorCurso(Model model) {
        List<AlunoCursoDTO> alunos = alunoService.listarAlunosPorCurso();
        model.addAttribute("alunos", alunos);
        return "aluno/alunosPorCurso";
    }
    
}
