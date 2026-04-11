package com.guilda.api.dto.request;

import com.guilda.api.model.NivelPerigo;
import com.guilda.api.model.StatusMissao;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record MissaoRequest(
        @NotBlank(message = "O titulo da missão é obrigatório")
        String titulo,
        @NotNull(message = "O nivel de perigo é obrigatório")
        NivelPerigo nivelPerigo,
        StatusMissao status,
        @NotNull(message = "A organizacao da missão é obrigatória")
        Long organizacaoId,
        LocalDateTime dataInicio,
        LocalDateTime dataTermino
) {
}
