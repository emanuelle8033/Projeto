package com.aula.produto.repository;

import com.aula.produto.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * ProdutoRepository
 *
 * Ao estender JpaRepository<Produto, Long>, ganhamos automaticamente:
 *   save()         → INSERT ou UPDATE
 *   findById()     → SELECT por ID
 *   findAll()      → SELECT todos
 *   deleteById()   → DELETE por ID
 *   existsById()   → verifica se existe
 *   count()        → conta registros
 *   ... e mais
 *
 * Métodos derivados por nome (Spring Data JPA gera o SQL automaticamente):
 */
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    // SELECT * FROM produtos WHERE nome LIKE %nome%
    List<Produto> findByNomeContaining(String nome);

    // SELECT * FROM produtos WHERE preco <= ?
    List<Produto> findByPrecoLessThanEqual(Double precoMaximo);

    // SELECT * FROM produtos WHERE categoria_id = ?
    List<Produto> findByCategoriaId(Long categoriaId);

    // SELECT * FROM produtos WHERE quantidade_estoque > 0
    List<Produto> findByQuantidadeEstoqueGreaterThan(Integer quantidade);

}
