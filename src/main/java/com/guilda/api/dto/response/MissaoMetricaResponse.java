package com.guilda.api.dto.response;

public record MissaoMetricaResponse(
        String titulo,
        String status,
        String nivelPerigo,
        long totalParticipantes,
        double totalRecompensaOuro
) {
}
