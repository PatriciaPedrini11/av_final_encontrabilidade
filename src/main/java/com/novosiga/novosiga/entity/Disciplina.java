package com.novosiga.novosiga.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Disciplina {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idDisciplina;

    @Column(nullable = false, length = 50)
    private String nomeDisciplina;

    @Column(nullable = false, length = 10)
    private String siglaDisciplina;

    @Column(nullable = false)
    private Integer cargaHorariaDisciplina;


    // Relacionamento com Curso
    @ManyToOne
    // Nullable para permitir a migração de disciplinas antigas que ainda não
    // possuem curso associado. O formulário continua exigindo este campo.
    @JoinColumn(name = "id_curso_fk")
    private Curso curso;


    // Relacionamento com Professor
    @ManyToOne
    // Nullable para permitir a migração de disciplinas antigas que ainda não
    // possuem professor associado. O formulário continua exigindo este campo.
    @JoinColumn(name = "id_professor_fk")
    private Professor professor;
}
