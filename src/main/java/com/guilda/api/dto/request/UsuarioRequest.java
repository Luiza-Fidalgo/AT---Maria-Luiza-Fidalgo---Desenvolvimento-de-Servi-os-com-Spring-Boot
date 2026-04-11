package com.guilda.api.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UsuarioRequest(
        @NotBlank(message = "O nome do usuario é obrigatório")
        String nome,
        @Email(message = "O email informado é inválido")
        @NotBlank(message = "O email do usuario é obrigatório")
        String email,
        @NotNull(message = "A organizacao do usuario é obrigatória")
        Long organizacaoId
) {
}
