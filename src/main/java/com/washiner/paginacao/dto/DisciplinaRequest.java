package com.washiner.paginacao.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DisciplinaRequest(

        @NotBlank(message = "Nome é obrigatório")
        String nome,

        @NotNull(message = "Professor é obrigatório")
        Long professorId
) {}
