package com.guilda.api.repository;

import com.guilda.api.model.document.ProdutoDocumento;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface ProdutoMongoRepository extends MongoRepository<ProdutoDocumento, String> {

    List<ProdutoDocumento> findByNomeContainingIgnoreCase(String nome);

    @Query("{'$or': [{'nome': {$regex: ?0, $options: 'i'}}, {'descricao': {$regex: ?0, $options: 'i'}}]}")
    List<ProdutoDocumento> buscarPorTermo(String termo);

    List<ProdutoDocumento> findByPrecoBetween(BigDecimal min, BigDecimal max);

    List<ProdutoDocumento> findByCategoriaIgnoreCaseAndRaridadeIgnoreCaseAndPrecoBetween(
            String categoria,
            String raridade,
            BigDecimal min,
            BigDecimal max
    );
}
