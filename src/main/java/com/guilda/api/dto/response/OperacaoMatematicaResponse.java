package com.guilda.api.dto.response;

import java.math.BigDecimal;

public record OperacaoMatematicaResponse(
        String operacao,
        BigDecimal valor1,
        BigDecimal valor2,
        BigDecimal resultado
) {
}
