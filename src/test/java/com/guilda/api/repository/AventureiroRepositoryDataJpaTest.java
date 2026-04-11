package com.guilda.api.repository;

import com.guilda.api.model.Aventureiro;
import com.guilda.api.model.Classe;
import com.guilda.api.model.Organizacao;
import com.guilda.api.model.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class AventureiroRepositoryDataJpaTest {

    @Autowired
    private AventureiroRepository aventureiroRepository;

    @Autowired
    private OrganizacaoRepository organizacaoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    void deveFiltrarAventureirosPorStatusClasseENivel() {
        Organizacao organizacao = new Organizacao();
        organizacao.setNome("Guilda de Teste");
        organizacao.setAtivo(true);
        organizacao = organizacaoRepository.save(organizacao);

        Usuario usuario = new Usuario();
        usuario.setNome("Responsavel");
        usuario.setEmail("responsavel@test.dev");
        usuario.setOrganizacao(organizacao);
        usuario = usuarioRepository.save(usuario);

        Aventureiro mago = new Aventureiro();
        mago.setNome("Merlin");
        mago.setClasse(Classe.MAGO);
        mago.setNivel(15);
        mago.setAtivo(true);
        mago.setOrganizacao(organizacao);
        mago.setUsuarioResponsavel(usuario);
        aventureiroRepository.save(mago);

        Aventureiro guerreiro = new Aventureiro();
        guerreiro.setNome("Brutus");
        guerreiro.setClasse(Classe.GUERREIRO);
        guerreiro.setNivel(8);
        guerreiro.setAtivo(true);
        guerreiro.setOrganizacao(organizacao);
        guerreiro.setUsuarioResponsavel(usuario);
        aventureiroRepository.save(guerreiro);

        Page<Aventureiro> resultado = aventureiroRepository.findByAtivoAndClasseAndNivelGreaterThanEqual(
                true,
                Classe.MAGO,
                10,
                PageRequest.of(0, 10)
        );

        assertThat(resultado.getContent()).hasSize(1);
        assertThat(resultado.getContent().get(0).getNome()).isEqualTo("Merlin");
    }
}
