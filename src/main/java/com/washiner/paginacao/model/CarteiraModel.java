package com.washiner.paginacao.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "carteiras")
@Getter @Setter @NoArgsConstructor
public class CarteiraModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String numero;

    // Carteira é ESPELHO — pertence a UM aluno
    // mappedBy aponta para o campo "carteira" lá no AlunoModel
    @OneToOne(mappedBy = "carteira")
    private AlunoModel aluno;
}
