package com.washiner.paginacao.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record AlunoRequest(

        @NotBlank(message = "Nome é obrigatório")
        String nome,

        @NotBlank(message = "Email é obrigatório")
        @Email(message = "Email inválido")
        String email,

        @NotNull(message = "Curso é obrigatório")
        Long cursoId,           // ← id do curso que o aluno pertence

        Long carteiraId,        // ← opcional — aluno pode não ter carteira ainda

        List<Long> disciplinaIds // ← lista de ids das disciplinas
) {}