package com.guilda.api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "participacoes_missao",
        schema = "aventura",
        uniqueConstraints = @UniqueConstraint(columnNames = {"missao_id", "aventureiro_id"})
)
public class ParticipacaoMissao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "missao_id")
    private Missao missao;

    @ManyToOne(optional = false)
    @JoinColumn(name = "aventureiro_id")
    private Aventureiro aventureiro;

    @Column(nullable = false)
    private String papel;

    private double recompensaOuro;
    private boolean destaque;

    @CreationTimestamp
    private LocalDateTime dataRegistro;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Missao getMissao() { return missao; }
    public void setMissao(Missao missao) { this.missao = missao; }

    public Aventureiro getAventureiro() { return aventureiro; }
    public void setAventureiro(Aventureiro aventureiro) { this.aventureiro = aventureiro; }

    public String getPapel() { return papel; }
    public void setPapel(String papel) { this.papel = papel; }

    public double getRecompensaOuro() { return recompensaOuro; }
    public void setRecompensaOuro(double recompensaOuro) { this.recompensaOuro = recompensaOuro; }

    public boolean isDestaque() { return destaque; }
    public void setDestaque(boolean destaque) { this.destaque = destaque; }

    public LocalDateTime getDataRegistro() { return dataRegistro; }
}
