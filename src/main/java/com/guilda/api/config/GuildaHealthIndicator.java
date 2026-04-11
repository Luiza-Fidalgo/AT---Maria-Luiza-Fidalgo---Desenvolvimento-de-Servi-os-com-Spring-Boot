package com.guilda.api.config;

import com.guilda.api.repository.AventureiroRepository;
import com.guilda.api.repository.MissaoRepository;
import com.guilda.api.repository.OrganizacaoRepository;
import com.guilda.api.repository.UsuarioRepository;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component("guilda")
public class GuildaHealthIndicator implements HealthIndicator {

    private final OrganizacaoRepository organizacaoRepository;
    private final UsuarioRepository usuarioRepository;
    private final AventureiroRepository aventureiroRepository;
    private final MissaoRepository missaoRepository;

    public GuildaHealthIndicator(
            OrganizacaoRepository organizacaoRepository,
            UsuarioRepository usuarioRepository,
            AventureiroRepository aventureiroRepository,
            MissaoRepository missaoRepository
    ) {
        this.organizacaoRepository = organizacaoRepository;
        this.usuarioRepository = usuarioRepository;
        this.aventureiroRepository = aventureiroRepository;
        this.missaoRepository = missaoRepository;
    }

    @Override
    public Health health() {
        try {
            return Health.up()
                    .withDetail("organizacoes", organizacaoRepository.count())
                    .withDetail("usuarios", usuarioRepository.count())
                    .withDetail("aventureiros", aventureiroRepository.count())
                    .withDetail("missoes", missaoRepository.count())
                    .build();
        } catch (Exception ex) {
            return Health.down(ex).build();
        }
    }
}
