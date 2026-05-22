package com.aula.produto.repository;

import com.aula.produto.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    // SELECT * FROM categorias WHERE nome = ?
    Categoria findByNome(String nome);

}
