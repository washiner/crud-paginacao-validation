package com.washiner.paginacao.dto;

import com.washiner.paginacao.model.CarteiraModel;

public record CarteiraResponse(
        Long id,
        String numero
) {
    public static CarteiraResponse from(CarteiraModel model) {
        return new CarteiraResponse(
                model.getId(),
                model.getNumero()
        );
    }
}