package com.guilda.api.specification;

import com.guilda.api.model.Missao;
import com.guilda.api.model.NivelPerigo;
import com.guilda.api.model.StatusMissao;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public final class MissaoSpecification {

    private MissaoSpecification() {
    }

    public static Specification<Missao> comFiltros(
            StatusMissao status,
            NivelPerigo nivelPerigo,
            LocalDateTime inicio,
            LocalDateTime fim
    ) {
        return (root, query, cb) -> {
            List<jakarta.persistence.criteria.Predicate> predicates = new ArrayList<>();

            if (status != null) {
                predicates.add(cb.equal(root.get("status"), status));
            }
            if (nivelPerigo != null) {
                predicates.add(cb.equal(root.get("nivelPerigo"), nivelPerigo));
            }
            if (inicio != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("dataCriacao"), inicio));
            }
            if (fim != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("dataCriacao"), fim));
            }

            return cb.and(predicates.toArray(new jakarta.persistence.criteria.Predicate[0]));
        };
    }
}
