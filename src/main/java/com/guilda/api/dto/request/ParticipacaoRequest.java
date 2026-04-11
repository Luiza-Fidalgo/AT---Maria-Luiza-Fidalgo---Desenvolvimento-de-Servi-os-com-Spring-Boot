package com.guilda.api.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ParticipacaoRequest(
        @NotNull(message = "O aventureiro é obrigatório")
        Long aventureiroId,
        @NotBlank(message = "O papel exercido na missão é obrigatório")
        String papel,
        @NotNull(message = "A recompensa em ouro é obrigatória")
        @Min(value = 0, message = "A recompensa em ouro não pode ser negativa")
        Double recompensaOuro,
        @NotNull(message = "O indicador de destaque é obrigatório")
        Boolean destaque
) {
}
