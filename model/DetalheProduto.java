package com.aula.produto.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

/**
 * Entidade DetalheProduto
 *
 * Representa informações extras de um produto (tabela "detalhes_produto").
 * Cada produto possui UM detalhe, e cada detalhe pertence a UM produto → @OneToOne
 */
@Entity
@Table(name = "detalhes_produto")
@Schema(description = "Detalhes técnicos de um produto")
public class DetalheProduto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID gerado automaticamente", example = "1")
    private Long id;

    @Column(name = "peso_kg")
    @Schema(description = "Peso do produto em kg", example = "1.5")
    private Double pesoKg;

    @Column(name = "dimensoes", length = 50)
    @Schema(description = "Dimensões do produto (L x A x P em cm)", example = "30x20x5 cm")
    private String dimensoes;

    @Column(name = "garantia_meses")
    @Schema(description = "Garantia em meses", example = "12")
    private Integer garantiaMeses;

    // ==============================================================
    // @OneToOne → UM produto possui UM detalhe (e vice-versa)
    // @JoinColumn → cria a coluna "produto_id" como FK nesta tabela
    // ==============================================================
    @OneToOne
    @JoinColumn(name = "produto_id", nullable = false)
    @Schema(description = "Produto ao qual este detalhe pertence")
    private Produto produto;

    // Construtores
    public DetalheProduto() {}

    public DetalheProduto(Double pesoKg, String dimensoes, Integer garantiaMeses, Produto produto) {
        this.pesoKg = pesoKg;
        this.dimensoes = dimensoes;
        this.garantiaMeses = garantiaMeses;
        this.produto = produto;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Double getPesoKg() { return pesoKg; }
    public void setPesoKg(Double pesoKg) { this.pesoKg = pesoKg; }

    public String getDimensoes() { return dimensoes; }
    public void setDimensoes(String dimensoes) { this.dimensoes = dimensoes; }

    public Integer getGarantiaMeses() { return garantiaMeses; }
    public void setGarantiaMeses(Integer garantiaMeses) { this.garantiaMeses = garantiaMeses; }

    public Produto getProduto() { return produto; }
    public void setProduto(Produto produto) { this.produto = produto; }
}
