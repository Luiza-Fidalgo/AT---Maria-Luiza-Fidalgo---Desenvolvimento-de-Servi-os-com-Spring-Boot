package com.guilda.api.controller;

import com.guilda.api.dto.request.MissaoRequest;
import com.guilda.api.dto.request.ParticipacaoRequest;
import com.guilda.api.dto.request.ParticipacaoUpdateRequest;
import com.guilda.api.dto.response.MissaoMetricaResponse;
import com.guilda.api.dto.response.RankingAventureiroResponse;
import com.guilda.api.model.Missao;
import com.guilda.api.model.NivelPerigo;
import com.guilda.api.model.ParticipacaoMissao;
import com.guilda.api.model.StatusMissao;
import com.guilda.api.service.MissaoTaticaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/missoes")
public class MissaoTaticaController {

    private final MissaoTaticaService service;

    public MissaoTaticaController(MissaoTaticaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Missao> criar(@Valid @RequestBody MissaoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(request));
    }

    @GetMapping
    public ResponseEntity<Page<Missao>> listar(
            @RequestParam(required = false) StatusMissao status,
            @RequestParam(required = false) NivelPerigo nivelPerigo,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(service.listar(status, nivelPerigo, inicio, fim, page, size));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Missao> atualizar(@PathVariable Long id, @Valid @RequestBody MissaoRequest request) {
        return ResponseEntity.ok(service.atualizar(id, request));
    }

    @GetMapping("/{id}/participacoes")
    public ResponseEntity<List<ParticipacaoMissao>> listarParticipacoes(@PathVariable Long id) {
        return ResponseEntity.ok(service.listarParticipacoes(id));
    }

    @PostMapping("/{id}/participacoes")
    public ResponseEntity<ParticipacaoMissao> adicionarParticipacao(
            @PathVariable Long id,
            @Valid @RequestBody ParticipacaoRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.adicionarParticipacao(id, request));
    }

    @PutMapping("/{id}/participacoes/{participacaoId}")
    public ResponseEntity<ParticipacaoMissao> atualizarParticipacao(
            @PathVariable Long id,
            @PathVariable Long participacaoId,
            @Valid @RequestBody ParticipacaoUpdateRequest request
    ) {
        return ResponseEntity.ok(service.atualizarParticipacao(id, participacaoId, request));
    }

    @DeleteMapping("/{id}/participacoes/{participacaoId}")
    public ResponseEntity<Void> removerParticipacao(@PathVariable Long id, @PathVariable Long participacaoId) {
        service.removerParticipacao(id, participacaoId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/metricas")
    public ResponseEntity<List<MissaoMetricaResponse>> obterMetricas() {
        return ResponseEntity.ok(service.obterMetricas());
    }

    @GetMapping("/ranking/tatico")
    public ResponseEntity<List<RankingAventureiroResponse>> obterRankingTatico() {
        return ResponseEntity.ok(service.obterRankingTatico());
    }
}
