package com.aula.produto.controller;

import com.aula.produto.model.Categoria;
import com.aula.produto.repository.CategoriaRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/categorias")
@Tag(name = "Categorias", description = "CRUD de categorias de produtos")
public class CategoriaController {

    @Autowired
    private CategoriaRepository categoriaRepository;

    // GET /api/categorias → lista todas as categorias
    @GetMapping
    @Operation(summary = "Listar todas as categorias")
    public List<Categoria> listarTodas() {
        return categoriaRepository.findAll();
    }

    // GET /api/categorias/{id} → busca por ID
    @GetMapping("/{id}")
    @Operation(summary = "Buscar categoria por ID")
    public ResponseEntity<Categoria> buscarPorId(
            @Parameter(description = "ID da categoria") @PathVariable Long id) {

        Optional<Categoria> categoria = categoriaRepository.findById(id);
        return categoria.map(ResponseEntity::ok)
                        .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/categorias → cria nova categoria
    @PostMapping
    @Operation(summary = "Criar uma nova categoria")
    public Categoria criarCategoria(@RequestBody Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    // PUT /api/categorias/{id} → atualiza categoria
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar uma categoria")
    public ResponseEntity<Categoria> atualizarCategoria(
            @PathVariable Long id,
            @RequestBody Categoria novaCategoria) {

        Optional<Categoria> optional = categoriaRepository.findById(id);

        if (optional.isPresent()) {
            Categoria categoria = optional.get();
            categoria.setNome(novaCategoria.getNome());
            categoria.setDescricao(novaCategoria.getDescricao());
            return ResponseEntity.ok(categoriaRepository.save(categoria));
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE /api/categorias/{id} → deleta categoria
    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar uma categoria")
    public ResponseEntity<Void> deletarCategoria(@PathVariable Long id) {
        if (categoriaRepository.existsById(id)) {
            categoriaRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
