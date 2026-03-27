package com.washiner.paginacao.dto;

import com.washiner.paginacao.model.ProfessorModel;

public record ProfessorResponse(
        Long id,
        String nome,
        String email
) {
    public static ProfessorResponse from(ProfessorModel model) {
        return new ProfessorResponse(
                model.getId(),
                model.getNome(),
                model.getEmail()
        );
    }
}