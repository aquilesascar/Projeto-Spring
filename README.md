# Sistema de Gestão Escolar (Spring Boot + HTML/JS)

Projeto acadêmico fullstack para cadastrar cursos e alunos. O backend é uma API REST em Java com Spring Boot e Spring Data JPA; o frontend é uma única página HTML com JavaScript puro que consome a API via `fetch`.

## Funcionalidades

- CRUD de **cursos** (nome)
- CRUD de **alunos** (nome, e-mail e curso), com relacionamento `@ManyToOne` aluno → curso
- Página web com formulários e listagens para as duas entidades, incluindo edição e exclusão
- CORS liberado nos controllers para o frontend local acessar a API

## Tecnologias

- Java 17
- Spring Boot 3.4.1 (Web, Data JPA, DevTools)
- Banco H2
- Maven (com Maven Wrapper)
- HTML, CSS e JavaScript (Fetch API)

## Endpoints

Base: `http://localhost:8080`

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/cursos` | Lista os cursos |
| POST | `/cursos` | Cria um curso |
| PUT | `/cursos/{id}` | Atualiza um curso |
| DELETE | `/cursos/{id}` | Remove um curso |
| GET | `/alunos` | Lista os alunos |
| POST | `/alunos` | Cadastra um aluno |
| PUT | `/alunos/{id}` | Atualiza um aluno |
| DELETE | `/alunos/{id}` | Remove um aluno |

Exemplo de corpo para `POST /alunos`:

```json
{ "nome": "Maria", "email": "maria@exemplo.com", "curso": { "id": 1 } }
```

## Estrutura do projeto

```
escola/
├── pom.xml
├── mvnw / mvnw.cmd
└── src/
    ├── frontend/index.html                 # interface web
    └── main/java/com/example/escola/
        ├── EscolaApplication.java          # classe principal
        ├── controller/                     # AlunoController, CursoController
        ├── model/                          # Aluno, Curso (entidades JPA)
        └── repository/                     # interfaces JpaRepository
```

## Como executar

Pré-requisito: JDK 17 ou superior.

1. Inicie a API a partir da pasta `escola`:

   ```bash
   ./mvnw spring-boot:run        # Linux/macOS
   .\mvnw.cmd spring-boot:run    # Windows
   ```

   A API sobe em `http://localhost:8080`.

2. Abra `escola/src/frontend/index.html` no navegador. A página usa `http://localhost:8080` como endereço da API.

Observação: o repositório não inclui um `application.properties` em `src/main/resources`, então a aplicação usa a configuração padrão do Spring Boot para o H2 (banco em memória). Os dados são perdidos quando a aplicação é encerrada.

## Autor

Aquiles Ascar: projeto acadêmico.
