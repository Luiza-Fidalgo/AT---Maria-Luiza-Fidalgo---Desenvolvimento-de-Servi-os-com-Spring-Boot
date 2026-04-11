package com.guilda.api.repository;

import com.guilda.api.model.ParticipacaoMissao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ParticipacaoMissaoRepository extends JpaRepository<ParticipacaoMissao, Long> {

    List<ParticipacaoMissao> findByMissaoId(Long missaoId);

    List<ParticipacaoMissao> findByAventureiroId(Long aventureiroId);

    boolean existsByMissaoIdAndAventureiroId(Long missaoId, Long aventureiroId);

    Optional<ParticipacaoMissao> findByIdAndMissaoId(Long id, Long missaoId);
}
