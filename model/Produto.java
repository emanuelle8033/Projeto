package com.aula.produto.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade Produto
 *
 * Representa a tabela "produtos" no banco de dados.
 *
 * Relacionamentos presentes:
 *   @ManyToOne  → Produto pertence a UMA Categoria
 *   @OneToOne   → Produto tem UM DetalheProduto
 *   @ManyToMany → Produto tem MUITOS Fornecedores
 *
 * Os 4 campos obrigatórios da tabela são:
 *   nome, preco, quantidadeEstoque, categoria (FK)
 */
@Entity
@Table(name = "produtos")
@Schema(description = "Entidade que representa um produto no sistema")
public class Produto {

    // ----------------------------------------------------------
    // Chave Primária
    // @Id              → campo é a PK
    // @GeneratedValue  → banco gera o valor (auto_increment)
    // ----------------------------------------------------------
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID gerado automaticamente pelo banco", example = "1")
    private Long id;

    // ----------------------------------------------------------
    // Campo 1: nome
    // @Column → mapeia para a coluna "nome" na tabela
    //   nullable = false → NOT NULL (campo obrigatório)
    //   length = 100     → VARCHAR(100)
    // ----------------------------------------------------------
    @Column(name = "nome", nullable = false, length = 100)
    @Schema(description = "Nome do produto", example = "Notebook Dell Inspiron 15")
    private String nome;

    // ----------------------------------------------------------
    // Campo 2: preco
    // ----------------------------------------------------------
    @Column(name = "preco", nullable = false)
    @Schema(description = "Preço do produto em reais", example = "2999.90")
    private Double preco;

    // ----------------------------------------------------------
    // Campo 3: quantidadeEstoque
    // ----------------------------------------------------------
    @Column(name = "quantidade_estoque", nullable = false)
    @Schema(description = "Quantidade disponível em estoque", example = "50")
    private Integer quantidadeEstoque;

    // ----------------------------------------------------------
    // Campo 4: descricao
    // ----------------------------------------------------------
    @Column(name = "descricao", length = 500)
    @Schema(description = "Descrição detalhada do produto", example = "Notebook com processador i5, 8GB RAM, SSD 256GB")
    private String descricao;

    // ==============================================================
    // RELACIONAMENTO 1: @ManyToOne
    // MUITOS produtos pertencem a UMA categoria
    //
    // @JoinColumn → cria a coluna "categoria_id" como FK nesta tabela
    // ==============================================================
    @ManyToOne
    @JoinColumn(name = "categoria_id")
    @Schema(description = "Categoria à qual o produto pertence")
    private Categoria categoria;

    // ==============================================================
    // RELACIONAMENTO 2: @OneToOne (lado inverso)
    // Produto tem UM DetalheProduto (mapeado no lado DetalheProduto)
    // ==============================================================
    @OneToOne(mappedBy = "produto", cascade = CascadeType.ALL)
    @Schema(description = "Detalhes técnicos do produto")
    private DetalheProduto detalhe;

    // ==============================================================
    // RELACIONAMENTO 3: @ManyToMany
    // MUITOS produtos ↔ MUITOS fornecedores
    //
    // @JoinTable → cria a tabela intermediária "produto_fornecedor"
    //   joinColumns        → FK deste lado (produto_id)
    //   inverseJoinColumns → FK do outro lado (fornecedor_id)
    // ==============================================================
    @ManyToMany
    @JoinTable(
        name = "produto_fornecedor",
        joinColumns = @JoinColumn(name = "produto_id"),
        inverseJoinColumns = @JoinColumn(name = "fornecedor_id")
    )
    @JsonIgnore // evita loop infinito na serialização JSON
    @Schema(description = "Fornecedores deste produto")
    private List<Fornecedor> fornecedores = new ArrayList<>();

    // Construtores
    public Produto() {}

    public Produto(String nome, Double preco, Integer quantidadeEstoque,
                   String descricao, Categoria categoria) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
        this.descricao = descricao;
        this.categoria = categoria;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Double getPreco() { return preco; }
    public void setPreco(Double preco) { this.preco = preco; }

    public Integer getQuantidadeEstoque() { return quantidadeEstoque; }
    public void setQuantidadeEstoque(Integer quantidadeEstoque) { this.quantidadeEstoque = quantidadeEstoque; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }

    public DetalheProduto getDetalhe() { return detalhe; }
    public void setDetalhe(DetalheProduto detalhe) { this.detalhe = detalhe; }

    public List<Fornecedor> getFornecedores() { return fornecedores; }
    public void setFornecedores(List<Fornecedor> fornecedores) { this.fornecedores = fornecedores; }
}
