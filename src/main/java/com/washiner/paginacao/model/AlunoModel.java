package com.washiner.paginacao.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "alunos")
@Getter @Setter @NoArgsConstructor
public class AlunoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String email;

    // Aluno é MANY — pertence a UM curso
    // DONO do relacionamento com Curso
    @ManyToOne
    @JoinColumn(name = "curso_id")
    private CursoModel curso;

    // Aluno é ONE — tem UMA carteira
    // DONO do relacionamento com Carteira
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "carteira_id")
    private CarteiraModel carteira;

    // Aluno é MANY — tem MUITAS disciplinas
    // DONO do relacionamento com Disciplina
    @ManyToMany
    @JoinTable(
            name = "aluno_disciplina",
            joinColumns = @JoinColumn(name = "aluno_id"),
            inverseJoinColumns = @JoinColumn(name = "disciplina_id")
    )
    private List<DisciplinaModel> disciplinas = new ArrayList<>();
}
