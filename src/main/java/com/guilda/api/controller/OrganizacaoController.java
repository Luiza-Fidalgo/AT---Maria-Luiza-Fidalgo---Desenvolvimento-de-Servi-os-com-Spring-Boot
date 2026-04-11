package com.guilda.api.controller;

import com.guilda.api.dto.request.OrganizacaoRequest;
import com.guilda.api.model.Organizacao;
import com.guilda.api.service.OrganizacaoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/organizacoes")
public class OrganizacaoController {

    private final OrganizacaoService service;

    public OrganizacaoController(OrganizacaoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Organizacao> criar(@Valid @RequestBody OrganizacaoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(request));
    }

    @GetMapping
    public ResponseEntity<List<Organizacao>> listar() {
        return ResponseEntity.ok(service.listar());
    }
}
