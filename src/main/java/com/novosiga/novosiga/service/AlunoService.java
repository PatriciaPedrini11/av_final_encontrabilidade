package com.novosiga.novosiga.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.novosiga.novosiga.dto.AlunoCursoDTO;
import com.novosiga.novosiga.entity.Aluno;
import com.novosiga.novosiga.repository.AlunoRepository;

@Service
public class AlunoService {

    // injeção de dependência do repositório de alunos
    @Autowired
    private AlunoRepository alunoRepository;

    // método para salvar um aluno
    public Aluno save(Aluno aluno) {
        return alunoRepository.save(aluno);
    }

    // método para listar todos os alunos
    public List<Aluno> findAll() {
        return alunoRepository.findAll();
    }

    // método para excluir um aluno pelo ID
    public void deleteById(Integer id) {
        alunoRepository.deleteById(id);
    }

    // método para buscar aluno pelo ID
    public Aluno findById(Integer id) {
        return alunoRepository.findById(id).orElse(null);
    }

    //método para listar todos os alunos ordenados por curso
    public List<AlunoCursoDTO> listarAlunosPorCurso() {
        return alunoRepository.listarAlunosPorCurso();
    }
}