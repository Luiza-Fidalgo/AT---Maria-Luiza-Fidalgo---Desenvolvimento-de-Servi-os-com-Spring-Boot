package com.guilda.api.service;

import com.guilda.api.dto.request.OrganizacaoRequest;
import com.guilda.api.exception.ResourceNotFoundException;
import com.guilda.api.model.Organizacao;
import com.guilda.api.repository.OrganizacaoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrganizacaoService {

    private final OrganizacaoRepository repository;

    public OrganizacaoService(OrganizacaoRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Organizacao criar(OrganizacaoRequest request) {
        Organizacao organizacao = new Organizacao();
        organizacao.setNome(request.nome().trim());
        organizacao.setAtivo(request.ativo() == null || request.ativo());
        return repository.save(organizacao);
    }

    @Transactional(readOnly = true)
    public List<Organizacao> listar() {
        return repository.findAll(Sort.by(Sort.Direction.ASC, "nome"));
    }

    @Transactional(readOnly = true)
    public Organizacao buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Organizacao não encontrada para o id " + id));
    }
}
