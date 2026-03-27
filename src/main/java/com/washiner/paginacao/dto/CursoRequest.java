package com.washiner.paginacao.dto;

import jakarta.validation.constraints.NotBlank;

public record CursoRequest(

        @NotBlank(message = "Nome é obrigatório")
        String nome
) {
}
