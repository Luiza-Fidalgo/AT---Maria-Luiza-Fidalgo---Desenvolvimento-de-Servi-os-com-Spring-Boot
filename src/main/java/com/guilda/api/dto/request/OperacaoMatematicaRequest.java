package com.guilda.api.dto.request;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record OperacaoMatematicaRequest(
        @NotNull(message = "O primeiro valor é obrigatório")
        BigDecimal valor1,
        @NotNull(message = "O segundo valor é obrigatório")
        BigDecimal valor2
) {
}
