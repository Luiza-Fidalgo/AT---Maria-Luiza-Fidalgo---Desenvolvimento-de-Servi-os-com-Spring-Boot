package com.guilda.api.dto.request;

import com.guilda.api.model.Classe;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AventureiroRequest(
        @NotBlank(message = "O nome do aventureiro é obrigatório")
        String nome,
        @NotNull(message = "A classe do aventureiro é obrigatória")
        Classe classe,
        @NotNull(message = "O nivel do aventureiro é obrigatório")
        @Min(value = 1, message = "O nivel mínimo é 1")
        @Max(value = 100, message = "O nivel máximo é 100")
        Integer nivel,
        @NotNull(message = "A organizacao do aventureiro é obrigatória")
        Long organizacaoId,
        @NotNull(message = "O usuario responsavel é obrigatório")
        Long usuarioResponsavelId
) {
}
