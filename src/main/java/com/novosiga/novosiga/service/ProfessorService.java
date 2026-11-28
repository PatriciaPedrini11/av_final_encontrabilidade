package com.novosiga.novosiga.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.novosiga.novosiga.entity.Professor;
import com.novosiga.novosiga.repository.ProfessorRepository;

@Service
public class ProfessorService {

    // injeção de dependência do repositório de professores
    @Autowired
    private ProfessorRepository professorRepository;

    // método para salvar um professor
    public Professor save(Professor professor) {
        return professorRepository.save(professor);
    }

    // método para listar todos os professores
    public List<Professor> findAll() {
        return professorRepository.findAll();
    }

    // método para excluir um professor pelo ID
    public void deleteById(Integer id) {
        professorRepository.deleteById(id);
    }

    // método para buscar professor pelo ID
    public Professor findById(Integer id) {
        return professorRepository.findById(id).orElse(null);
    }
}