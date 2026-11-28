package com.novosiga.novosiga.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.novosiga.novosiga.entity.Disciplina;
import com.novosiga.novosiga.repository.DisciplinaRepository;

@Service
public class DisciplinaService {

    // injeção de dependência do repositório de disciplinas
    @Autowired
    private DisciplinaRepository disciplinaRepository;

    // método para salvar uma disciplina
    public Disciplina save(Disciplina disciplina) {
        return disciplinaRepository.save(disciplina);
    }

    // método para listar todas as disciplinas
    public List<Disciplina> findAll() {
        return disciplinaRepository.findAll();
    }

    // método para excluir uma disciplina pelo ID
    public void deleteById(Integer id) {
        disciplinaRepository.deleteById(id);
    }

    // método para buscar disciplina pelo ID
    public Disciplina findById(Integer id) {
        return disciplinaRepository.findById(id).orElse(null);
    }
}
