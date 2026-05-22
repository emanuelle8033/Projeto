package com.aula.produto.repository;

import com.aula.produto.model.DetalheProduto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DetalheProdutoRepository extends JpaRepository<DetalheProduto, Long> {

    // Busca o detalhe de um produto específico pelo ID do produto
    Optional<DetalheProduto> findByProdutoId(Long produtoId);

}
