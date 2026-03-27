package com.washiner.paginacao.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "disciplinas")
@Getter @Setter @NoArgsConstructor
public class DisciplinaModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    // Disciplina é MANY — pertence a UM professor
    // DONO do relacionamento com Professor
    @ManyToOne
    @JoinColumn(name = "professor_id")
    private ProfessorModel professor;

    // Disciplina é MANY — tem MUITOS alunos
    // ESPELHO do relacionamento com Aluno
    @ManyToMany(mappedBy = "disciplinas")
    private List<AlunoModel> alunos = new ArrayList<>();
}
