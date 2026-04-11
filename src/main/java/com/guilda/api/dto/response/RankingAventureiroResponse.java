package com.guilda.api.dto.response;

public record RankingAventureiroResponse(
        String nome,
        long totalMissoes,
        double totalRecompensaOuro,
        long totalDestaques
) {
}
