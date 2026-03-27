package com.washiner.paginacao.dto;

import com.washiner.paginacao.model.DisciplinaModel;

public record DisciplinaResponse(
        Long id,
        String nome,
        String professorNome  // ← só o nome do professor, não o objeto inteiro
) {
    public static DisciplinaResponse from(DisciplinaModel model) {
        return new DisciplinaResponse(
                model.getId(),
                model.getNome(),
                model.getProfessor().getNome()  // ← pega só o nome
        );
    }
}

//Percebeu o que fizemos no `DisciplinaResponse`?
//```
//Não retornamos o ProfessorModel inteiro
//Retornamos só o nome do professor
//Isso evita o loop infinito que vimos antes!