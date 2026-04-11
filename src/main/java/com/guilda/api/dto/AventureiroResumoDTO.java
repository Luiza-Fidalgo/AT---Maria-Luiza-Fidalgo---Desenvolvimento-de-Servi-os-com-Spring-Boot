package com.guilda.api.dto;
import com.guilda.api.model.Classe;

public class AventureiroResumoDTO {
    private Long id;
    private String nome;
    private String classe;
    private int nivel;
    private boolean ativo;

    public AventureiroResumoDTO(Long id, String nome, String classe, int nivel, boolean ativo) {
        this.id = id;
        this.nome = nome;
        this.classe = classe;
        this.nivel = nivel;
        this.ativo = ativo;
    }

    // Getters
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getClasse() { return classe; }
    public int getNivel() { return nivel; }
    public boolean isAtivo() { return ativo; }
}