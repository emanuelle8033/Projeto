package com.aula.produto.controller;

import com.aula.produto.model.DetalheProduto;
import com.aula.produto.repository.DetalheProdutoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/detalhes")
@Tag(name = "Detalhes de Produto", description = "CRUD de detalhes técnicos dos produtos")
public class DetalheProdutoController {

    @Autowired
    private DetalheProdutoRepository detalheRepository;

    // GET /api/detalhes → lista todos os detalhes
    @GetMapping
    @Operation(summary = "Listar todos os detalhes de produtos")
    public List<DetalheProduto> listarTodos() {
        return detalheRepository.findAll();
    }

    // GET /api/detalhes/{id} → busca por ID
    @GetMapping("/{id}")
    @Operation(summary = "Buscar detalhe por ID")
    public ResponseEntity<DetalheProduto> buscarPorId(
            @Parameter(description = "ID do detalhe") @PathVariable Long id) {

        Optional<DetalheProduto> detalhe = detalheRepository.findById(id);
        return detalhe.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/detalhes/produto/{produtoId} → busca pelo ID do produto
    @GetMapping("/produto/{produtoId}")
    @Operation(summary = "Buscar detalhes de um produto específico")
    public ResponseEntity<DetalheProduto> buscarPorProduto(
            @Parameter(description = "ID do produto") @PathVariable Long produtoId) {

        Optional<DetalheProduto> detalhe = detalheRepository.findByProdutoId(produtoId);
        return detalhe.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/detalhes → cria detalhe
    @PostMapping
    @Operation(summary = "Cadastrar detalhes de um produto")
    public DetalheProduto criarDetalhe(@RequestBody DetalheProduto detalhe) {
        return detalheRepository.save(detalhe);
    }

    // PUT /api/detalhes/{id} → atualiza detalhe
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar detalhes de um produto")
    public ResponseEntity<DetalheProduto> atualizarDetalhe(
            @PathVariable Long id,
            @RequestBody DetalheProduto novoDetalhe) {

        Optional<DetalheProduto> optional = detalheRepository.findById(id);

        if (optional.isPresent()) {
            DetalheProduto detalhe = optional.get();
            detalhe.setPesoKg(novoDetalhe.getPesoKg());
            detalhe.setDimensoes(novoDetalhe.getDimensoes());
            detalhe.setGarantiaMeses(novoDetalhe.getGarantiaMeses());
            return ResponseEntity.ok(detalheRepository.save(detalhe));
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE /api/detalhes/{id} → deleta detalhe
    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar detalhes de um produto")
    public ResponseEntity<Void> deletarDetalhe(@PathVariable Long id) {
        if (detalheRepository.existsById(id)) {
            detalheRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
