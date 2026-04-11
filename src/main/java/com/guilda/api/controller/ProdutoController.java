package com.guilda.api.controller;

import com.guilda.api.dto.ProdutoDTO;
import com.guilda.api.dto.request.ProdutoRequest;
import com.guilda.api.service.ProdutoSearchService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoSearchService searchService;

    public ProdutoController(ProdutoSearchService searchService) {
        this.searchService = searchService;
    }

    @PostMapping
    public ResponseEntity<ProdutoDTO> criar(@Valid @RequestBody ProdutoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(searchService.criar(request));
    }

    @GetMapping
    public ResponseEntity<List<ProdutoDTO>> listarTodos() {
        return ResponseEntity.ok(searchService.listarTodos());
    }

    @GetMapping("/busca/fuzzy")
    public ResponseEntity<List<ProdutoDTO>> buscaFuzzy(@RequestParam String termo) {
        return ResponseEntity.ok(searchService.buscaFuzzy(termo));
    }

    @GetMapping("/busca/multicampos")
    public ResponseEntity<List<ProdutoDTO>> buscaMulticampos(@RequestParam String termo) {
        return ResponseEntity.ok(searchService.buscaMulticampos(termo));
    }

    @GetMapping("/busca/faixa-preco")
    public ResponseEntity<List<ProdutoDTO>> buscaPorPreco(@RequestParam BigDecimal min, @RequestParam BigDecimal max) {
        return ResponseEntity.ok(searchService.buscaPorPreco(min, max));
    }

    @GetMapping("/busca/avancada")
    public ResponseEntity<List<ProdutoDTO>> buscaAvancada(
            @RequestParam String categoria,
            @RequestParam String raridade,
            @RequestParam BigDecimal min,
            @RequestParam BigDecimal max
    ) {
        return ResponseEntity.ok(searchService.buscaAvancada(categoria, raridade, min, max));
    }
}
