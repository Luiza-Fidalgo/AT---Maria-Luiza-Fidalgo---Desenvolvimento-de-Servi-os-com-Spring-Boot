package com.guilda.api.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Immutable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Immutable
@Table(name = "mv_painel_tatico_missao", schema = "operacoes")
@Getter
@Setter
public class PainelTaticoMissao {
    @Id
    private Long missaoId;
    private String titulo;
    private String status;
    private String nivelPerigo;
    private Long organizacaoId;
    private Integer totalParticipantes;
    private Double nivelMedioEquipe;
    private BigDecimal totalRecompensa;
    private Integer totalMvps;
    private Integer participantesComCompanheiro;
    private LocalDateTime ultimaAtualizacao;
    private Double indiceProntidao;
}