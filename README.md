<div align="center">
  <img src="https://img.icons8.com/fluency/96/graduation-cap.png" alt="Logo Gestão de Cursos" width="72" />
  <h1>API REST — Gestão de Cursos, Alunos e Matrículas</h1>
  <p>Projeto desenvolvido para a <strong>Atividade Avaliativa 2</strong> da <strong>UC10</strong> (<em>Programar aplicação web com integração em servidores de banco de dados</em>), ministrada pelo Prof. Celso Furtado (Senac SP).</p>

![Java](https://img.shields.io/badge/Java-25-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2.0-6DB33F?style=flat-square&logo=spring-boot&logoColor=white)
![SQLite](https://img.shields.io/badge/SQLite-Database-003B57?style=flat-square&logo=sqlite&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI_3-85EA2D?style=flat-square&logo=swagger&logoColor=black)
</div>

---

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