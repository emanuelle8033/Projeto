package com.aula.produto.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade Fornecedor
 *
 * Representa a tabela "fornecedores" no banco de dados.
 * Um fornecedor pode fornecer MUITOS produtos,
 * e um produto pode ter MUITOS fornecedores → @ManyToMany
 */
@Entity
@Table(name = "fornecedores")
@Schema(description = "Fornecedor de produtos")
public class Fornecedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID gerado automaticamente", example = "1")
    private Long id;

    @Column(name = "nome", nullable = false, length = 100)
    @Schema(description = "Nome do fornecedor", example = "Tech Distribuidora Ltda")
    private String nome;

    @Column(name = "cnpj", nullable = false, unique = true, length = 18)
    @Schema(description = "CNPJ do fornecedor", example = "12.345.678/0001-99")
    private String cnpj;

    @Column(name = "telefone", length = 20)
    @Schema(description = "Telefone de contato", example = "(11) 99999-9999")
    private String telefone;

    // ==============================================================
    // @ManyToMany → MUITOS fornecedores ↔ MUITOS produtos
    //
    // @JoinTable → cria a tabela intermediária "produto_fornecedor"
    //   joinColumns         → FK desta entidade (fornecedor_id)
    //   inverseJoinColumns  → FK da outra entidade (produto_id)
    // ==============================================================
    @ManyToMany(mappedBy = "fornecedores")
    @Schema(description = "Produtos fornecidos por este fornecedor")
    private List<Produto> produtos = new ArrayList<>();

    // Construtores
    public Fornecedor() {}

    public Fornecedor(String nome, String cnpj, String telefone) {
        this.nome = nome;
        this.cnpj = cnpj;
        this.telefone = telefone;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public List<Produto> getProdutos() { return produtos; }
    public void setProdutos(List<Produto> produtos) { this.produtos = produtos; }
}
