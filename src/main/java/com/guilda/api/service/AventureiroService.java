package com.guilda.api.service;

import com.guilda.api.dto.AventureiroResumoDTO;
import com.guilda.api.dto.request.AventureiroRequest;
import com.guilda.api.dto.request.AventureiroUpdateRequest;
import com.guilda.api.dto.request.CompanheiroRequest;
import com.guilda.api.exception.BusinessRuleException;
import com.guilda.api.exception.ResourceNotFoundException;
import com.guilda.api.model.Aventureiro;
import com.guilda.api.model.Classe;
import com.guilda.api.model.Companheiro;
import com.guilda.api.model.Organizacao;
import com.guilda.api.model.ParticipacaoMissao;
import com.guilda.api.model.StatusMissao;
import com.guilda.api.model.Usuario;
import com.guilda.api.repository.AventureiroRepository;
import com.guilda.api.repository.ParticipacaoMissaoRepository;
import com.guilda.api.specification.AventureiroSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AventureiroService {

    private final AventureiroRepository repository;
    private final ParticipacaoMissaoRepository participacaoMissaoRepository;
    private final OrganizacaoService organizacaoService;
    private final UsuarioService usuarioService;

    public AventureiroService(
            AventureiroRepository repository,
            ParticipacaoMissaoRepository participacaoMissaoRepository,
            OrganizacaoService organizacaoService,
            UsuarioService usuarioService
    ) {
        this.repository = repository;
        this.participacaoMissaoRepository = participacaoMissaoRepository;
        this.organizacaoService = organizacaoService;
        this.usuarioService = usuarioService;
    }

    @Transactional
    public Aventureiro registrar(AventureiroRequest request) {
        Organizacao organizacao = organizacaoService.buscarEntidade(request.organizacaoId());
        Usuario usuario = usuarioService.buscarEntidade(request.usuarioResponsavelId());
        validarUsuarioDaOrganizacao(usuario, organizacao);

        Aventureiro aventureiro = new Aventureiro();
        aventureiro.setNome(request.nome().trim());
        aventureiro.setClasse(request.classe());
        aventureiro.setNivel(request.nivel());
        aventureiro.setAtivo(true);
        aventureiro.setOrganizacao(organizacao);
        aventureiro.setUsuarioResponsavel(usuario);
        aventureiro.setCompanheiro(null);
        return repository.save(aventureiro);
    }

    @Transactional(readOnly = true)
    public Page<AventureiroResumoDTO> listar(
            String nome,
            Classe classe,
            Boolean ativo,
            Integer nivelMin,
            int page,
            int size
    ) {
        int sizeNormalizado = Math.min(Math.max(size, 1), 50);
        PageRequest pageRequest = PageRequest.of(page, sizeNormalizado, Sort.by(Sort.Direction.ASC, "nome"));

        return repository.findAll(
                        AventureiroSpecification.comFiltros(nome, classe, ativo, nivelMin),
                        pageRequest
                )
                .map(this::toResumoDTO);
    }

    @Transactional(readOnly = true)
    public List<Aventureiro> listarRecentes() {
        return repository.findByDataCriacaoAfter(LocalDateTime.now().minusDays(15));
    }

    @Transactional
    public Aventureiro atualizar(Long id, AventureiroUpdateRequest request) {
        Aventureiro aventureiro = buscarEntidade(id);
        aventureiro.setNome(request.nome().trim());
        aventureiro.setClasse(request.classe());
        aventureiro.setNivel(request.nivel());
        return repository.save(aventureiro);
    }

    @Transactional
    public Aventureiro recrutar(Long id) {
        Aventureiro aventureiro = buscarEntidade(id);
        aventureiro.setAtivo(true);
        return repository.save(aventureiro);
    }

    @Transactional
    public Aventureiro definirCompanheiro(Long id, CompanheiroRequest request) {
        Aventureiro aventureiro = buscarEntidade(id);
        Companheiro companheiro = new Companheiro();
        companheiro.setNome(request.nome().trim());
        companheiro.setEspecie(request.especie());
        companheiro.setLealdade(request.lealdade());
        companheiro.setAventureiro(aventureiro);
        aventureiro.setCompanheiro(companheiro);
        return repository.save(aventureiro);
    }

    @Transactional
    public void removerCompanheiro(Long id) {
        Aventureiro aventureiro = buscarEntidade(id);
        aventureiro.setCompanheiro(null);
        repository.save(aventureiro);
    }

    @Transactional
    public Aventureiro encerrarVinculo(Long id) {
        Aventureiro aventureiro = buscarEntidade(id);
        List<ParticipacaoMissao> participacoes = participacaoMissaoRepository.findByAventureiroId(id);
        boolean possuiMissaoEmAndamento = participacoes.stream()
                .map(ParticipacaoMissao::getMissao)
                .anyMatch(missao -> missao.getStatus() == StatusMissao.EM_ANDAMENTO);

        if (possuiMissaoEmAndamento) {
            throw new BusinessRuleException(
                    "Não é possível encerrar o vínculo de um aventureiro associado a uma missão em andamento"
            );
        }

        aventureiro.setAtivo(false);
        return repository.save(aventureiro);
    }

    @Transactional(readOnly = true)
    public Aventureiro buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aventureiro não encontrado para o id " + id));
    }

    private void validarUsuarioDaOrganizacao(Usuario usuario, Organizacao organizacao) {
        if (usuario.getOrganizacao() != null && !usuario.getOrganizacao().getId().equals(organizacao.getId())) {
            throw new BusinessRuleException("O usuario responsável precisa pertencer à mesma organizacao do aventureiro");
        }
    }

    private AventureiroResumoDTO toResumoDTO(Aventureiro aventureiro) {
        return new AventureiroResumoDTO(
                aventureiro.getId(),
                aventureiro.getNome(),
                aventureiro.getClasse().name(),
                aventureiro.getNivel(),
                aventureiro.isAtivo()
        );
    }
}
