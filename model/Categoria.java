package com.aula.produto.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade Categoria
 *
 * Representa a tabela "categorias" no banco de dados.
 * Uma categoria pode ter MUITOS produtos → @OneToMany
 */
@Entity
@Table(name = "categorias")
@Schema(description = "Categoria de produtos")
public class Categoria {

    // @Id → chave primária
    // @GeneratedValue(IDENTITY) → auto_increment no banco
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID gerado automaticamente", example = "1")
    private Long id;

    @Column(name = "nome", nullable = false, length = 50)
    @Schema(description = "Nome da categoria", example = "Eletrônicos")
    private String nome;

    @Column(name = "descricao", length = 200)
    @Schema(description = "Descrição da categoria", example = "Dispositivos eletrônicos em geral")
    private String descricao;

    // ==============================================================
    // @OneToMany → UMA categoria possui MUITOS produtos
    //
    // mappedBy = "categoria" → quem gerencia a FK é o lado Produto
    // cascade = ALL          → operações em Categoria replicam nos Produtos
    // ==============================================================
    @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL)
    @Schema(description = "Lista de produtos desta categoria")
    private List<Produto> produtos = new ArrayList<>();

    // Construtores
    public Categoria() {}

    public Categoria(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public List<Produto> getProdutos() { return produtos; }
    public void setProdutos(List<Produto> produtos) { this.produtos = produtos; }
}
