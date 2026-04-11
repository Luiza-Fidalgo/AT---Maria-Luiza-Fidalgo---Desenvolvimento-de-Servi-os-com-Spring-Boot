package com.guilda.api.service.math;

import com.guilda.api.dto.response.OperacaoMatematicaResponse;
import com.guilda.api.exception.BusinessRuleException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class OperacaoMatematicaService {

    public OperacaoMatematicaResponse somar(BigDecimal valor1, BigDecimal valor2) {
        return new OperacaoMatematicaResponse("soma", valor1, valor2, valor1.add(valor2));
    }

    public OperacaoMatematicaResponse subtrair(BigDecimal valor1, BigDecimal valor2) {
        return new OperacaoMatematicaResponse("subtracao", valor1, valor2, valor1.subtract(valor2));
    }

    public OperacaoMatematicaResponse multiplicar(BigDecimal valor1, BigDecimal valor2) {
        return new OperacaoMatematicaResponse("multiplicacao", valor1, valor2, valor1.multiply(valor2));
    }

    public OperacaoMatematicaResponse dividir(BigDecimal valor1, BigDecimal valor2) {
        if (BigDecimal.ZERO.compareTo(valor2) == 0) {
            throw new BusinessRuleException("Não é possível dividir por zero");
        }
        return new OperacaoMatematicaResponse("divisao", valor1, valor2, valor1.divide(valor2, 4, RoundingMode.HALF_UP));
    }

    public OperacaoMatematicaResponse potencializar(BigDecimal valor1, BigDecimal valor2) {
        return new OperacaoMatematicaResponse(
                "potencia",
                valor1,
                valor2,
                BigDecimal.valueOf(Math.pow(valor1.doubleValue(), valor2.doubleValue()))
        );
    }
}
