package com.guilda.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record OrganizacaoRequest(
        @NotBlank(message = "O nome da organizacao é obrigatório")
        @Size(max = 120, message = "O nome da organizacao deve ter até 120 caracteres")
        String nome,
        Boolean ativo
) {
}
