package com.aula.produto.controller;

import com.aula.produto.model.Fornecedor;
import com.aula.produto.repository.FornecedorRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/fornecedores")
@Tag(name = "Fornecedores", description = "CRUD de fornecedores")
public class FornecedorController {

    @Autowired
    private FornecedorRepository fornecedorRepository;

    // GET /api/fornecedores → lista todos os fornecedores
    @GetMapping
    @Operation(summary = "Listar todos os fornecedores")
    public List<Fornecedor> listarTodos() {
        return fornecedorRepository.findAll();
    }

    // GET /api/fornecedores/{id} → busca por ID
    @GetMapping("/{id}")
    @Operation(summary = "Buscar fornecedor por ID")
    public ResponseEntity<Fornecedor> buscarPorId(
            @Parameter(description = "ID do fornecedor") @PathVariable Long id) {

        Optional<Fornecedor> fornecedor = fornecedorRepository.findById(id);
        return fornecedor.map(ResponseEntity::ok)
                         .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/fornecedores → cria novo fornecedor
    @PostMapping
    @Operation(summary = "Criar um novo fornecedor")
    public Fornecedor criarFornecedor(@RequestBody Fornecedor fornecedor) {
        return fornecedorRepository.save(fornecedor);
    }

    // PUT /api/fornecedores/{id} → atualiza fornecedor
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar um fornecedor")
    public ResponseEntity<Fornecedor> atualizarFornecedor(
            @PathVariable Long id,
            @RequestBody Fornecedor novoFornecedor) {

        Optional<Fornecedor> optional = fornecedorRepository.findById(id);

        if (optional.isPresent()) {
            Fornecedor fornecedor = optional.get();
            fornecedor.setNome(novoFornecedor.getNome());
            fornecedor.setCnpj(novoFornecedor.getCnpj());
            fornecedor.setTelefone(novoFornecedor.getTelefone());
            return ResponseEntity.ok(fornecedorRepository.save(fornecedor));
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE /api/fornecedores/{id} → deleta fornecedor
    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar um fornecedor")
    public ResponseEntity<Void> deletarFornecedor(@PathVariable Long id) {
        if (fornecedorRepository.existsById(id)) {
            fornecedorRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
