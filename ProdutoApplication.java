package com.aula.produto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication: ativa o Spring Boot, o escaneamento de componentes
// e a autoconfiguração (inclui JPA, Web, etc.)
@SpringBootApplication
public class ProdutoApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProdutoApplication.class, args);
    }

}
