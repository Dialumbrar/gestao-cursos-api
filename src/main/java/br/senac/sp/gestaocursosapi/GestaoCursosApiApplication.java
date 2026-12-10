package br.senac.sp.gestaocursosapi;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = "API de Gestão de Cursos, Alunos e Matrículas",
                version = "1.0.0",
                description = "API RESTful desenvolvida com Spring Boot, Spring Data JPA, SQLite e Bean Validation para a Atividade Avaliativa 2 (UC10 - Senac SP).",
                contact = @Contact(
                        name = "Thiago Jonas Santos",
                        url = "https://github.com/Dialumbrar/gestao-cursos-api"
                )
        )
)
public class GestaoCursosApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestaoCursosApiApplication.class, args);
    }
}