package com.guilda.api.controller;

import com.guilda.api.dto.AventureiroResumoDTO;
import com.guilda.api.dto.request.AventureiroRequest;
import com.guilda.api.dto.request.AventureiroUpdateRequest;
import com.guilda.api.dto.request.CompanheiroRequest;
import com.guilda.api.model.Aventureiro;
import com.guilda.api.model.Classe;
import com.guilda.api.service.AventureiroService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/aventureiros")
public class AventureiroController {

    private final AventureiroService service;

    public AventureiroController(AventureiroService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Aventureiro> registrar(@Valid @RequestBody AventureiroRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.registrar(request));
    }

    @GetMapping
    public ResponseEntity<Page<AventureiroResumoDTO>> listar(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Classe classe,
            @RequestParam(required = false) Boolean ativo,
            @RequestParam(defaultValue = "1") Integer nivelMin,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(service.listar(nome, classe, ativo, nivelMin, page, size));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Aventureiro> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody AventureiroUpdateRequest request
    ) {
        return ResponseEntity.ok(service.atualizar(id, request));
    }

    @PatchMapping("/{id}/recrutar")
    public ResponseEntity<Aventureiro> recrutar(@PathVariable Long id) {
        return ResponseEntity.ok(service.recrutar(id));
    }

    @PutMapping("/{id}/companheiro")
    public ResponseEntity<Aventureiro> definirCompanheiro(
            @PathVariable Long id,
            @Valid @RequestBody CompanheiroRequest request
    ) {
        return ResponseEntity.ok(service.definirCompanheiro(id, request));
    }

    @DeleteMapping("/{id}/companheiro")
    public ResponseEntity<Void> removerCompanheiro(@PathVariable Long id) {
        service.removerCompanheiro(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/recentes")
    public ResponseEntity<List<Aventureiro>> listarRecentes() {
        return ResponseEntity.ok(service.listarRecentes());
    }

    @PatchMapping("/{id}/encerrar")
    public ResponseEntity<Aventureiro> encerrarVinculo(@PathVariable Long id) {
        return ResponseEntity.ok(service.encerrarVinculo(id));
    }
}
