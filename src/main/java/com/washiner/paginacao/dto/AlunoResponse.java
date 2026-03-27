package com.washiner.paginacao.dto;

import com.washiner.paginacao.model.AlunoModel;
import java.util.List;

public record AlunoResponse(
        Long id,
        String nome,
        String email,
        String cursoNome,              // ← só o nome do curso
        String carteiraNome,           // ← só o número da carteira
        List<String> disciplinasNomes  // ← só os nomes das disciplinas
) {
    public static AlunoResponse from(AlunoModel model) {
        return new AlunoResponse(
                model.getId(),
                model.getNome(),
                model.getEmail(),
                model.getCurso().getNome(),
                model.getCarteira() != null
                        ? model.getCarteira().getNumero()
                        : null,         // ← carteira pode ser nula
                model.getDisciplinas()
                        .stream()
                        .map(d -> d.getNome())
                        .toList()       // ← pega só os nomes das disciplinas
        );
    }
}
//```
//
//Percebeu o padrão?
//        ```
//Nunca retornamos objetos inteiros no Response
//Sempre pegamos só os campos necessários
//cursoNome        → só o nome, não o CursoModel inteiro
//carteiraNome     → só o número, não o CarteiraModel inteiro
//disciplinasNomes → só os nomes, não a lista de DisciplinaModel
