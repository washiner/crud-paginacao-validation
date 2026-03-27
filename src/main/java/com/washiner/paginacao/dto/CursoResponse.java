package com.washiner.paginacao.dto;

import com.washiner.paginacao.model.CursoModel;
import jakarta.validation.constraints.NotBlank;

public record CursoResponse(

        Long id,
        String nome

) {
    public static CursoResponse from(CursoModel cursoModel){
        return new CursoResponse(
                cursoModel.getId(),
                cursoModel.getNome()
        );
    }
}