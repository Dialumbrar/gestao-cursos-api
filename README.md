# API REST - Gestão de Alunos, Cursos e Matrículas

Projeto desenvolvido para a **Atividade Avaliativa 2** da **UC10** (*Programar aplicação web com integração em servidores de banco de dados*), ministrada pelo Prof. Celso Furtado (Senac SP).

## Tecnologias Utilizadas

* **Java 25** & **Spring Boot 4.2.0**
* **Spring Web** (endpoints RESTful)
* **Spring Data JPA** & **SQLite** (persistência local em arquivo)
* **Bean Validation** (validação declarativa nos DTOs de entrada)
* **Springdoc OpenAPI / Swagger UI** (documentação interativa)

## Estrutura de Pastas

```text
gestao-cursos-api/
├── src/main/java/br/senac/sp/gestaocursosapi/
│   ├── controller/   # Endpoints REST (CRUD completo para Alunos, Cursos e Matrículas)
│   ├── service/      # Regras de negócio e mapeamento entre entidades e DTOs
│   ├── repository/   # Interfaces JpaRepository
│   ├── model/        # Entidades JPA (Aluno, Curso e Matricula como associativa)
│   ├── dto/          # Contratos explícitos de Request, Response e Resumo
│   └── exception/    # Tratamento centralizado com @RestControllerAdvice
├── src/main/resources/
│   └── application.properties
├── testes/           # Casos de teste e evidências (prints do Swagger UI)
└── pom.xml