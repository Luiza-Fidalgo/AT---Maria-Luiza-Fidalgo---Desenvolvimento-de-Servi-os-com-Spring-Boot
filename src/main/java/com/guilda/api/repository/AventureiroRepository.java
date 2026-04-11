package com.guilda.api.repository;

import com.guilda.api.model.Aventureiro;
import com.guilda.api.model.Classe;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AventureiroRepository extends JpaRepository<Aventureiro, Long>, JpaSpecificationExecutor<Aventureiro> {

    Page<Aventureiro> findByAtivoAndClasseAndNivelGreaterThanEqual(
            boolean ativo, Classe classe, int nivel, Pageable pageable);

    Page<Aventureiro> findByNomeContainingIgnoreCase(String nome, Pageable pageable);

    List<Aventureiro> findByDataCriacaoAfter(LocalDateTime data);

    boolean existsByUsuarioResponsavelId(Long usuarioId);

    @Query("SELECT a.nome, COUNT(p), COALESCE(SUM(p.recompensaOuro), 0), " +
            "COALESCE(SUM(CASE WHEN p.destaque = true THEN 1 ELSE 0 END), 0) " +
            "FROM Aventureiro a JOIN ParticipacaoMissao p ON p.aventureiro = a " +
            "GROUP BY a.id, a.nome ORDER BY COUNT(p) DESC")
    List<Object[]> buscarRankingDeParticipacao();
}
