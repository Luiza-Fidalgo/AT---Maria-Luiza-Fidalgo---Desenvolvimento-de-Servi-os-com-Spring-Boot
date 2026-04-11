package com.guilda.api.specification;

import com.guilda.api.model.Aventureiro;
import com.guilda.api.model.Classe;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public final class AventureiroSpecification {

    private AventureiroSpecification() {
    }

    public static Specification<Aventureiro> comFiltros(String nome, Classe classe, Boolean ativo, Integer nivelMin) {
        return (root, query, cb) -> {
            List<jakarta.persistence.criteria.Predicate> predicates = new ArrayList<>();

            if (StringUtils.hasText(nome)) {
                predicates.add(cb.like(cb.lower(root.get("nome")), "%" + nome.toLowerCase() + "%"));
            }
            if (classe != null) {
                predicates.add(cb.equal(root.get("classe"), classe));
            }
            if (ativo != null) {
                predicates.add(cb.equal(root.get("ativo"), ativo));
            }
            if (nivelMin != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("nivel"), nivelMin));
            }

            return cb.and(predicates.toArray(new jakarta.persistence.criteria.Predicate[0]));
        };
    }
}
