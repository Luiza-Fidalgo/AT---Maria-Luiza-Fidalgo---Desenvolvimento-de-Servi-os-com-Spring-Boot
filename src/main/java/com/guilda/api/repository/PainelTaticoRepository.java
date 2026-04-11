package com.guilda.api.repository;

import com.guilda.api.model.PainelTaticoMissao;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface PainelTaticoRepository extends JpaRepository<PainelTaticoMissao, Long> {
    List<PainelTaticoMissao> findByUltimaAtualizacaoAfterOrderByIndiceProntidaoDesc(LocalDateTime data, Pageable pageable);
}