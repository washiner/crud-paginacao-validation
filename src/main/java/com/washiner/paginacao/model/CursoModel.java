package com.washiner.paginacao.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "cursos")
@Getter @Setter @NoArgsConstructor
public class CursoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    // Curso é o ONE — tem MUITOS alunos
    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL)
    private List<AlunoModel> alunos = new ArrayList<>();
}