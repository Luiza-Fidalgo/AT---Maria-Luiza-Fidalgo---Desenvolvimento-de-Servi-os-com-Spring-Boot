package com.guilda.api.service;

import com.guilda.api.dto.request.UsuarioRequest;
import com.guilda.api.exception.ConflictException;
import com.guilda.api.exception.ResourceNotFoundException;
import com.guilda.api.model.Usuario;
import com.guilda.api.repository.UsuarioRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final OrganizacaoService organizacaoService;

    public UsuarioService(UsuarioRepository repository, OrganizacaoService organizacaoService) {
        this.repository = repository;
        this.organizacaoService = organizacaoService;
    }

    @Transactional
    public Usuario criar(UsuarioRequest request) {
        String emailNormalizado = request.email().trim().toLowerCase();
        repository.findByEmailIgnoreCase(emailNormalizado)
                .ifPresent(usuario -> {
                    throw new ConflictException("Já existe um usuario cadastrado com o email " + emailNormalizado);
                });

        Usuario usuario = new Usuario();
        usuario.setNome(request.nome().trim());
        usuario.setEmail(emailNormalizado);
        usuario.setOrganizacao(organizacaoService.buscarEntidade(request.organizacaoId()));
        return repository.save(usuario);
    }

    @Transactional(readOnly = true)
    public List<Usuario> listar() {
        return repository.findAll(Sort.by(Sort.Direction.ASC, "nome"));
    }

    @Transactional(readOnly = true)
    public Usuario buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario não encontrado para o id " + id));
    }
}
