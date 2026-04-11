package com.guilda.api.service;

import com.guilda.api.dto.ProdutoDTO;
import com.guilda.api.dto.request.ProdutoRequest;
import com.guilda.api.model.document.ProdutoDocumento;
import com.guilda.api.repository.ProdutoMongoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProdutoSearchService {

    private final ProdutoMongoRepository repository;

    public ProdutoSearchService(ProdutoMongoRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ProdutoDTO criar(ProdutoRequest request) {
        ProdutoDocumento documento = new ProdutoDocumento();
        documento.setNome(request.nome().trim());
        documento.setDescricao(request.descricao().trim());
        documento.setCategoria(request.categoria().trim());
        documento.setRaridade(request.raridade().trim());
        documento.setPreco(request.preco());
        return toDto(repository.save(documento));
    }

    @Transactional(readOnly = true)
    public List<ProdutoDTO> listarTodos() {
        return repository.findAll(Sort.by(Sort.Direction.ASC, "nome"))
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ProdutoDTO> buscaFuzzy(String termo) {
        return repository.findByNomeContainingIgnoreCase(termo)
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ProdutoDTO> buscaMulticampos(String termo) {
        return repository.buscarPorTermo(termo)
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ProdutoDTO> buscaPorPreco(BigDecimal min, BigDecimal max) {
        return repository.findByPrecoBetween(min, max)
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ProdutoDTO> buscaAvancada(String categoria, String raridade, BigDecimal min, BigDecimal max) {
        return repository.findByCategoriaIgnoreCaseAndRaridadeIgnoreCaseAndPrecoBetween(categoria, raridade, min, max)
                .stream()
                .map(this::toDto)
                .toList();
    }

    private ProdutoDTO toDto(ProdutoDocumento documento) {
        return new ProdutoDTO(
                documento.getId(),
                documento.getNome(),
                documento.getDescricao(),
                documento.getCategoria(),
                documento.getRaridade(),
                documento.getPreco()
        );
    }
}
