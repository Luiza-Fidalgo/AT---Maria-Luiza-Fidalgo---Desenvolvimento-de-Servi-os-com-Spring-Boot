package com.guilda.api.repository;

import com.guilda.api.model.Missao;
import com.guilda.api.model.NivelPerigo;
import com.guilda.api.model.StatusMissao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface MissaoRepository extends JpaRepository<Missao, Long>, JpaSpecificationExecutor<Missao> {

    Page<Missao> findByStatusAndNivelPerigoAndDataCriacaoBetween(
            StatusMissao status, NivelPerigo nivel, LocalDateTime inicio, LocalDateTime fim, Pageable pageable);

    @Query("SELECT m.titulo, m.status, m.nivelPerigo, COUNT(p), COALESCE(SUM(p.recompensaOuro), 0) " +
            "FROM Missao m LEFT JOIN ParticipacaoMissao p ON p.missao = m " +
            "GROUP BY m.id, m.titulo, m.status, m.nivelPerigo")
    List<Object[]> getRelatorioMissoesComMetricas();
}
