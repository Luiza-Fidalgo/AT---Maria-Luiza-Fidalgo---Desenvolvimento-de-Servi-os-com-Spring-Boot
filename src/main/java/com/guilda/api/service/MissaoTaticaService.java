package com.guilda.api.service;

import com.guilda.api.dto.request.MissaoRequest;
import com.guilda.api.dto.request.ParticipacaoRequest;
import com.guilda.api.dto.request.ParticipacaoUpdateRequest;
import com.guilda.api.dto.response.MissaoMetricaResponse;
import com.guilda.api.dto.response.RankingAventureiroResponse;
import com.guilda.api.exception.BusinessRuleException;
import com.guilda.api.exception.ConflictException;
import com.guilda.api.exception.ResourceNotFoundException;
import com.guilda.api.model.Aventureiro;
import com.guilda.api.model.Missao;
import com.guilda.api.model.NivelPerigo;
import com.guilda.api.model.ParticipacaoMissao;
import com.guilda.api.model.StatusMissao;
import com.guilda.api.repository.AventureiroRepository;
import com.guilda.api.repository.MissaoRepository;
import com.guilda.api.repository.ParticipacaoMissaoRepository;
import com.guilda.api.specification.MissaoSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MissaoTaticaService {

    private final MissaoRepository missaoRepository;
    private final ParticipacaoMissaoRepository participacaoMissaoRepository;
    private final AventureiroRepository aventureiroRepository;
    private final OrganizacaoService organizacaoService;
    private final RankingCacheService rankingCacheService;

    public MissaoTaticaService(
            MissaoRepository missaoRepository,
            ParticipacaoMissaoRepository participacaoMissaoRepository,
            AventureiroRepository aventureiroRepository,
            OrganizacaoService organizacaoService,
            RankingCacheService rankingCacheService
    ) {
        this.missaoRepository = missaoRepository;
        this.participacaoMissaoRepository = participacaoMissaoRepository;
        this.aventureiroRepository = aventureiroRepository;
        this.organizacaoService = organizacaoService;
        this.rankingCacheService = rankingCacheService;
    }

    @Transactional
    public Missao criar(MissaoRequest request) {
        validarDatas(request.dataInicio(), request.dataTermino());

        Missao missao = new Missao();
        missao.setTitulo(request.titulo().trim());
        missao.setNivelPerigo(request.nivelPerigo());
        missao.setStatus(request.status() == null ? StatusMissao.PLANEJADA : request.status());
        missao.setOrganizacao(organizacaoService.buscarEntidade(request.organizacaoId()));
        missao.setDataInicio(request.dataInicio());
        missao.setDataTermino(request.dataTermino());
        sincronizarStatusEDatas(missao);
        return missaoRepository.save(missao);
    }

    @Transactional(readOnly = true)
    public Page<Missao> listar(
            StatusMissao status,
            NivelPerigo nivelPerigo,
            LocalDateTime inicio,
            LocalDateTime fim,
            int page,
            int size
    ) {
        int sizeNormalizado = Math.min(Math.max(size, 1), 50);
        PageRequest pageRequest = PageRequest.of(page, sizeNormalizado, Sort.by(Sort.Direction.DESC, "dataCriacao"));
        return missaoRepository.findAll(MissaoSpecification.comFiltros(status, nivelPerigo, inicio, fim), pageRequest);
    }

    @Transactional
    public Missao atualizar(Long id, MissaoRequest request) {
        validarDatas(request.dataInicio(), request.dataTermino());

        Missao missao = buscarEntidade(id);
        missao.setTitulo(request.titulo().trim());
        missao.setNivelPerigo(request.nivelPerigo());
        missao.setStatus(request.status() == null ? missao.getStatus() : request.status());
        missao.setOrganizacao(organizacaoService.buscarEntidade(request.organizacaoId()));
        missao.setDataInicio(request.dataInicio());
        missao.setDataTermino(request.dataTermino());
        sincronizarStatusEDatas(missao);
        return missaoRepository.save(missao);
    }

    @Transactional(readOnly = true)
    public List<ParticipacaoMissao> listarParticipacoes(Long missaoId) {
        buscarEntidade(missaoId);
        return participacaoMissaoRepository.findByMissaoId(missaoId);
    }

    @Transactional
    public ParticipacaoMissao adicionarParticipacao(Long missaoId, ParticipacaoRequest request) {
        Missao missao = buscarEntidade(missaoId);
        validarMissaoEditavel(missao);

        Aventureiro aventureiro = aventureiroRepository.findById(request.aventureiroId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Aventureiro não encontrado para o id " + request.aventureiroId()
                ));

        if (!aventureiro.isAtivo()) {
            throw new BusinessRuleException("Apenas aventureiros ativos podem ser vinculados a missões");
        }
        if (!aventureiro.getOrganizacao().getId().equals(missao.getOrganizacao().getId())) {
            throw new BusinessRuleException("A missão e o aventureiro precisam pertencer à mesma organizacao");
        }
        if (participacaoMissaoRepository.existsByMissaoIdAndAventureiroId(missaoId, request.aventureiroId())) {
            throw new ConflictException("O aventureiro já participa desta missão");
        }

        ParticipacaoMissao participacao = new ParticipacaoMissao();
        participacao.setMissao(missao);
        participacao.setAventureiro(aventureiro);
        participacao.setPapel(request.papel().trim());
        participacao.setRecompensaOuro(request.recompensaOuro());
        participacao.setDestaque(request.destaque());

        ParticipacaoMissao salva = participacaoMissaoRepository.save(participacao);
        rankingCacheService.invalidarRankingAventureiros();
        return salva;
    }

    @Transactional
    public ParticipacaoMissao atualizarParticipacao(Long missaoId, Long participacaoId, ParticipacaoUpdateRequest request) {
        Missao missao = buscarEntidade(missaoId);
        validarMissaoEditavel(missao);

        ParticipacaoMissao participacao = participacaoMissaoRepository.findByIdAndMissaoId(participacaoId, missaoId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Participação não encontrada para o id " + participacaoId + " na missão " + missaoId
                ));

        participacao.setPapel(request.papel().trim());
        participacao.setRecompensaOuro(request.recompensaOuro());
        participacao.setDestaque(request.destaque());

        ParticipacaoMissao salva = participacaoMissaoRepository.save(participacao);
        rankingCacheService.invalidarRankingAventureiros();
        return salva;
    }

    @Transactional
    public void removerParticipacao(Long missaoId, Long participacaoId) {
        Missao missao = buscarEntidade(missaoId);
        validarMissaoEditavel(missao);

        ParticipacaoMissao participacao = participacaoMissaoRepository.findByIdAndMissaoId(participacaoId, missaoId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Participação não encontrada para o id " + participacaoId + " na missão " + missaoId
                ));

        participacaoMissaoRepository.delete(participacao);
        rankingCacheService.invalidarRankingAventureiros();
    }

    @Transactional(readOnly = true)
    public List<RankingAventureiroResponse> obterRankingTatico() {
        return rankingCacheService.obterOuGerarRankingAventureiros(() ->
                aventureiroRepository.buscarRankingDeParticipacao()
                        .stream()
                        .map(this::mapearRanking)
                        .toList()
        );
    }

    @Transactional(readOnly = true)
    public List<MissaoMetricaResponse> obterMetricas() {
        return missaoRepository.getRelatorioMissoesComMetricas()
                .stream()
                .map(this::mapearMetrica)
                .toList();
    }

    @Transactional(readOnly = true)
    public Missao buscarEntidade(Long id) {
        return missaoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Missão não encontrada para o id " + id));
    }

    private void validarDatas(LocalDateTime dataInicio, LocalDateTime dataTermino) {
        if (dataInicio != null && dataTermino != null && dataInicio.isAfter(dataTermino)) {
            throw new BusinessRuleException("A data de início não pode ser maior que a data de término");
        }
    }

    private void sincronizarStatusEDatas(Missao missao) {
        if (missao.getStatus() == StatusMissao.EM_ANDAMENTO && missao.getDataInicio() == null) {
            missao.setDataInicio(LocalDateTime.now());
        }
        if ((missao.getStatus() == StatusMissao.CONCLUIDA || missao.getStatus() == StatusMissao.CANCELADA)
                && missao.getDataTermino() == null) {
            missao.setDataTermino(LocalDateTime.now());
        }
    }

    private void validarMissaoEditavel(Missao missao) {
        if (missao.getStatus() == StatusMissao.CONCLUIDA || missao.getStatus() == StatusMissao.CANCELADA) {
            throw new BusinessRuleException("Missões concluídas ou canceladas não podem ser alteradas");
        }
    }

    private RankingAventureiroResponse mapearRanking(Object[] linha) {
        return new RankingAventureiroResponse(
                String.valueOf(linha[0]),
                ((Number) linha[1]).longValue(),
                ((Number) linha[2]).doubleValue(),
                ((Number) linha[3]).longValue()
        );
    }

    private MissaoMetricaResponse mapearMetrica(Object[] linha) {
        return new MissaoMetricaResponse(
                String.valueOf(linha[0]),
                String.valueOf(linha[1]),
                String.valueOf(linha[2]),
                ((Number) linha[3]).longValue(),
                ((Number) linha[4]).doubleValue()
        );
    }
}
