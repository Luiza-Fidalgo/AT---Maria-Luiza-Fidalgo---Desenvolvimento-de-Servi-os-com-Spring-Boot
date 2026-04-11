package com.guilda.api.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ProdutoRequest(
        @NotBlank(message = "O nome do produto é obrigatório")
        String nome,
        @NotBlank(message = "A descrição do produto é obrigatória")
        String descricao,
        @NotBlank(message = "A categoria do produto é obrigatória")
        String categoria,
        @NotBlank(message = "A raridade do produto é obrigatória")
        String raridade,
        @NotNull(message = "O preço do produto é obrigatório")
        @DecimalMin(value = "0.0", inclusive = false, message = "O preço deve ser maior que zero")
        BigDecimal preco
) {
}
