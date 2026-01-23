# Sistema de Gestão Escolar (Spring Boot + Frontend Simples)

Este é um projeto Fullstack desenvolvido como atividade acadêmica. O sistema permite o gerenciamento de **Cursos** e **Alunos**, com um Backend robusto em Java Spring Boot e um Frontend leve em HTML/JS puro.

## 🚀 Tecnologias Utilizadas

### Backend
* **Java 17**: Linguagem de programação.
* **Spring Boot 3.4.1**: Framework para criação da API REST.
* **Spring Data JPA**: Para persistência de dados.
* **H2 Database**: Banco de dados em memória/local (não requer instalação).
* **Maven**: Gerenciador de dependências.

### Frontend
* **HTML5 & CSS3**: Estrutura e estilo simples.
* **JavaScript (Vanilla)**: Consumo da API via `fetch`.

## ⚙️ Funcionalidades

O sistema possui um CRUD (Criar, Ler, Atualizar, Deletar) completo para:
1.  **Cursos**: Cadastro de disciplinas (ex: Matemática, História).
2.  **Alunos**: Cadastro de estudantes vinculados a um Curso existente.

## 🛠️ Como Executar o Projeto

### Pré-requisitos
* Java JDK 17 ou superior instalado.

### Passo 1: Executar o Backend (API)

1.  Abra o terminal na pasta raiz do projeto (`escola`).
2.  Execute o comando abaixo (Windows):
    ```powershell
    .\mvnw.cmd spring-boot:run
    ```
    *Ou se estiver no Linux/Mac:* `./mvnw spring-boot:run`
3.  Aguarde a mensagem `Started EscolaApplication` no terminal.
4.  O servidor estará rodando em: `http://localhost:8080`

### Passo 2: Executar o Frontend

1.  Navegue até a pasta `src/frontend`.
2.  Abra o arquivo `index.html` em qualquer navegador moderno (Chrome, Edge, Firefox).
3.  O sistema se conectará automaticamente ao Backend local.

## 📚 Documentação da API

A aplicação expõe os seguintes endpoints REST:

| Método | Endpoint  | Descrição |
| :--- | :--- | :--- |
| `GET` | `/cursos` | Lista todos os cursos |
| `POST` | `/cursos` | Cria um novo curso |
| `PUT` | `/cursos/{id}` | Atualiza um curso |
| `DELETE`| `/cursos/{id}` | Remove um curso |
| `GET` | `/alunos` | Lista todos os alunos |
| `POST` | `/alunos` | Matricula um aluno |
| `PUT` | `/alunos/{id}` | Atualiza dados do aluno |
| `DELETE`| `/alunos/{id}` | Remove um aluno |

## 📦 Estrutura do Banco de Dados

O projeto utiliza o banco H2 configurado para salvar dados localmente na pasta `./data/escola_db`.
Para resetar o banco de dados, basta apagar a pasta `data` na raiz do projeto.

---
Desenvolvido para fins educacionais.