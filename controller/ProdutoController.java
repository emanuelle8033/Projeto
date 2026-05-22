package com.aula.produto.controller;

import com.aula.produto.model.Produto;
import com.aula.produto.repository.ProdutoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * ProdutoController
 *
 * @RestController   → classe é um Controller REST (retorna JSON)
 * @RequestMapping   → rota base: /api/produtos
 * @Tag              → documentação Swagger (agrupa endpoints)
 */
@RestController
@RequestMapping("/api/produtos")
@Tag(name = "Produtos", description = "CRUD completo de produtos")
public class ProdutoController {

    // @Autowired → injeção de dependência (Spring cria e injeta o objeto)
    @Autowired
    private ProdutoRepository produtoRepository;

    // ================================================================
    // GET /api/produtos
    // Lista todos os produtos
    // ================================================================
    @GetMapping
    @Operation(summary = "Listar todos os produtos")
    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    // ================================================================
    // GET /api/produtos/{id}
    // Busca produto por ID
    // @PathVariable → captura o {id} da URL
    // ================================================================
    @GetMapping("/{id}")
    @Operation(summary = "Buscar produto por ID")
    public ResponseEntity<Produto> buscarPorId(
            @Parameter(description = "ID do produto") @PathVariable Long id) {

        Optional<Produto> produto = produtoRepository.findById(id);

        if (produto.isPresent()) {
            return ResponseEntity.ok(produto.get());     // 200 OK
        }
        return ResponseEntity.notFound().build();         // 404 Not Found
    }

    // ================================================================
    // GET /api/produtos/buscar?nome=notebook
    // Busca produtos pelo nome (parcial)
    // @RequestParam → captura parâmetro da query string (?nome=...)
    // ================================================================
    @GetMapping("/buscar")
    @Operation(summary = "Buscar produtos pelo nome (busca parcial)")
    public List<Produto> buscarPorNome(
            @Parameter(description = "Trecho do nome do produto") @RequestParam String nome) {
        return produtoRepository.findByNomeContaining(nome);
    }

    // ================================================================
    // GET /api/produtos/em-estoque
    // Retorna apenas produtos com estoque disponível
    // ================================================================
    @GetMapping("/em-estoque")
    @Operation(summary = "Listar produtos com estoque disponível")
    public List<Produto> listarEmEstoque() {
        return produtoRepository.findByQuantidadeEstoqueGreaterThan(0);
    }

    // ================================================================
    // GET /api/produtos/preco?maximo=500
    // Filtra produtos por preço máximo
    // ================================================================
    @GetMapping("/preco")
    @Operation(summary = "Listar produtos até um preço máximo")
    public List<Produto> filtrarPorPreco(
            @Parameter(description = "Preço máximo") @RequestParam Double maximo) {
        return produtoRepository.findByPrecoLessThanEqual(maximo);
    }

    // ================================================================
    // GET /api/produtos/categoria/{categoriaId}
    // Lista produtos de uma categoria
    // ================================================================
    @GetMapping("/categoria/{categoriaId}")
    @Operation(summary = "Listar produtos por categoria")
    public List<Produto> listarPorCategoria(
            @Parameter(description = "ID da categoria") @PathVariable Long categoriaId) {
        return produtoRepository.findByCategoriaId(categoriaId);
    }

    // ================================================================
    // POST /api/produtos
    // Cria um novo produto
    // @RequestBody → converte o JSON da requisição em objeto Produto
    // ================================================================
    @PostMapping
    @Operation(summary = "Criar um novo produto")
    public Produto criarProduto(@RequestBody Produto produto) {
        return produtoRepository.save(produto);
    }

    // ================================================================
    // PUT /api/produtos/{id}
    // Atualiza um produto existente
    // ================================================================
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar um produto existente")
    public ResponseEntity<Produto> atualizarProduto(
            @Parameter(description = "ID do produto") @PathVariable Long id,
            @RequestBody Produto novoProduto) {

        Optional<Produto> optionalProduto = produtoRepository.findById(id);

        if (optionalProduto.isPresent()) {
            Produto produto = optionalProduto.get();

            // Atualiza os 4 campos principais
            produto.setNome(novoProduto.getNome());
            produto.setPreco(novoProduto.getPreco());
            produto.setQuantidadeEstoque(novoProduto.getQuantidadeEstoque());
            produto.setDescricao(novoProduto.getDescricao());

            // Atualiza a categoria se informada
            if (novoProduto.getCategoria() != null) {
                produto.setCategoria(novoProduto.getCategoria());
            }

            return ResponseEntity.ok(produtoRepository.save(produto)); // 200 OK
        }
        return ResponseEntity.notFound().build(); // 404 Not Found
    }

    // ================================================================
    // DELETE /api/produtos/{id}
    // Deleta um produto pelo ID
    // ================================================================
    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar um produto")
    public ResponseEntity<Void> deletarProduto(
            @Parameter(description = "ID do produto") @PathVariable Long id) {

        if (produtoRepository.existsById(id)) {
            produtoRepository.deleteById(id);
            return ResponseEntity.noContent().build(); // 204 No Content
        }
        return ResponseEntity.notFound().build();       // 404 Not Found
    }
}
