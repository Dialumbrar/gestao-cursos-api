# Casos de Teste — API Gestão de Cursos

Evidências executadas via Swagger UI (`http://localhost:8080/`).

| ID | Cenário | Endpoint | Entrada / Condição | Status | Evidência |
| :--- | :--- | :--- | :--- | :---: | :--- |
| CT01 | Cadastrar aluno válido | `POST /alunos` | `nome` >= 2 chars, `email` válido | `201 Created` | [Ver print](./02-post-alunos-201-created.png) |
| CT02 | Validar entrada inválida de aluno | `POST /alunos` | `nome` com 1 char e `email` malformado | `400 Bad Request` | [Ver print](./03-post-alunos-400-validacao.png) |
| CT03 | Cadastrar curso válido | `POST /cursos` | `titulo` >= 3 chars, `cargaHoraria` > 0, `ativo` | `201 Created` | [Ver print](./04-post-cursos-201-created.png) |
| CT04 | Realizar matrícula vinculando aluno e curso | `POST /matriculas` | `dataMatricula`, `alunoId: 1`, `cursoId: 1` | `201 Created` | [Ver print](./05-post-matriculas-201-created.png) |
| CT05 | Bloquear matrícula duplicada | `POST /matriculas` | Mesmo `alunoId` e `cursoId` já cadastrados | `400 Bad Request` | Validado via regra de negócio |
| CT06 | Consultar matrícula inexistente | `GET /matriculas/999` | ID não cadastrado no banco SQLite | `404 Not Found` | Validado via `@RestControllerAdvice` |