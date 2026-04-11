package com.guilda.api.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.guilda.api.dto.response.RankingAventureiroResponse;
import org.springframework.data.redis.RedisConnectionFailureException;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.Duration;
import java.util.List;
import java.util.function.Supplier;

@Service
public class RankingCacheService {

    private static final String RANKING_AVENTUREIROS_KEY = "guilda:ranking:aventureiros";

    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper;

    public RankingCacheService(StringRedisTemplate redisTemplate, ObjectMapper objectMapper) {
        this.redisTemplate = redisTemplate;
        this.objectMapper = objectMapper;
    }

    public List<RankingAventureiroResponse> obterOuGerarRankingAventureiros(
            Supplier<List<RankingAventureiroResponse>> supplier
    ) {
        try {
            String cache = redisTemplate.opsForValue().get(RANKING_AVENTUREIROS_KEY);
            if (StringUtils.hasText(cache)) {
                return objectMapper.readValue(cache, new TypeReference<>() {
                });
            }
        } catch (RedisConnectionFailureException | JsonProcessingException ignored) {
            return supplier.get();
        }

        List<RankingAventureiroResponse> ranking = supplier.get();
        try {
            redisTemplate.opsForValue().set(
                    RANKING_AVENTUREIROS_KEY,
                    objectMapper.writeValueAsString(ranking),
                    Duration.ofMinutes(10)
            );
        } catch (RedisConnectionFailureException | JsonProcessingException ignored) {
            return ranking;
        }
        return ranking;
    }

    public void invalidarRankingAventureiros() {
        try {
            redisTemplate.delete(RANKING_AVENTUREIROS_KEY);
        } catch (RedisConnectionFailureException ignored) {
        }
    }
}
