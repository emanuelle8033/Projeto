# 📦 API de Produtos — Spring Boot + JPA

API REST para cadastro de **produtos, categorias, fornecedores e detalhes de produto**, feita com Spring Boot e Spring Data JPA sobre MySQL. O foco do projeto é praticar o mapeamento dos três tipos de relacionamento do JPA.

## 🔗 Relacionamentos

| Relacionamento | Entre | Anotação |
|---|---|---|
| Muitos para um | Produto → Categoria | `@ManyToOne` |
| Um para um | Produto → DetalheProduto | `@OneToOne` |
| Muitos para muitos | Produto ↔ Fornecedor | `@ManyToMany` |

## 🛠️ Tecnologias

- Java 17
- Spring Boot (Web e Data JPA)
- Hibernate
- MySQL
- Swagger / OpenAPI (springdoc)

## 🔌 Endpoints

| Recurso | Rota base | Operações |
|---|---|---|
| Produtos | `/api/produtos` | CRUD, busca por nome (`/buscar`), em estoque (`/em-estoque`), por preço (`/preco`) e por categoria (`/categoria/{id}`) |
| Categorias | `/api/categorias` | CRUD |
| Fornecedores | `/api/fornecedores` | CRUD |
| Detalhes do produto | `/api/detalhes` | CRUD e busca por produto (`/produto/{produtoId}`) |

## 🚀 Como executar

1. Crie o banco no MySQL:
   ```sql
   CREATE DATABASE aula_jpa;
   ```
2. Defina usuário e senha do banco como variáveis de ambiente:
   ```bash
   export DB_USERNAME=root
   export DB_PASSWORD=sua_senha
   ```
3. Rode a aplicação:
   ```bash
   mvn spring-boot:run
   ```
4. Abra a documentação no Swagger: `http://localhost:8080/swagger-ui.html`

As tabelas são criadas automaticamente pelo Hibernate (`ddl-auto=update`).

## 👩‍💻 Autora

**Emanuelle Almeida** — [github.com/emanuelle8033](https://github.com/emanuelle8033)
