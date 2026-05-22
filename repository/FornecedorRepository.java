package com.aula.produto.repository;

import com.aula.produto.model.Fornecedor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FornecedorRepository extends JpaRepository<Fornecedor, Long> {

    // SELECT * FROM fornecedores WHERE cnpj = ?
    Fornecedor findByCnpj(String cnpj);

}
