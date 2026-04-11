package com.guilda.api.dto.request;

import com.guilda.api.model.Especie;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CompanheiroRequest(
        @NotBlank(message = "O nome do companheiro é obrigatório")
        String nome,
        @NotNull(message = "A especie do companheiro é obrigatória")
        Especie especie,
        @NotNull(message = "O indice de lealdade é obrigatório")
        @Min(value = 0, message = "O indice de lealdade mínimo é 0")
        @Max(value = 100, message = "O indice de lealdade máximo é 100")
        Integer lealdade
) {
}
