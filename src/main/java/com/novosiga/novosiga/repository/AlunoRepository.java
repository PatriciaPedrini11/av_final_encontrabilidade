package com.novosiga.novosiga.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.novosiga.novosiga.dto.AlunoCursoDTO;
import com.novosiga.novosiga.entity.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Integer> {

    @Query("""
            SELECT new com.novosiga.novosiga.dto.AlunoCursoDTO(
                a.nomeAluno,
                c.nomeCurso
            )
            FROM Aluno a
            JOIN a.curso c
            ORDER BY c.nomeCurso, a.nomeAluno
            """)
    List<AlunoCursoDTO> listarAlunosPorCurso();
}
