package com.washiner.paginacao.exception;

public record ErroResponse(
        int status,
        String mensagem
) {}
