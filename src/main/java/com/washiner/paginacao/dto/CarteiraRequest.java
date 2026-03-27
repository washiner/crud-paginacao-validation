package com.washiner.paginacao.dto;

import jakarta.validation.constraints.NotBlank;

public record CarteiraRequest(

        @NotBlank(message = "Número é obrigatório")
        String numero
) {}
