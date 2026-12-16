# Candidaturas API

![CI](https://github.com/eduardoxz23r/candidaturas-api/actions/workflows/ci.yml/badge.svg?branch=main)
![CD](https://github.com/eduardoxz23r/candidaturas-api/actions/workflows/cd.yml/badge.svg?branch=main)

API REST para registrar e controlar candidaturas de vagas. Permite cadastrar, consultar, atualizar, listar e remover candidaturas, com os dados guardados em PostgreSQL

Os testes automatizados usam JUnit 5 e Mockito, e um CI roda os testes a cada push e um CD publica a imagem Docker a cada merge na main

## Tecnologias

- Java 21
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- Docker
- Mockito
- JUnit 5
- GitHub Actions
- GitHub Container Registry (GHCR)

## Como rodar?

1. Abra o Docker Desktop e espere aparecer o Engine running
2. Copie o arquivo `.env.example` para o `.env` na raiz do projeto e preencha as variáveis `BANCO_NOME`, `BANCO_USER` e `BANCO_PASSWORD`.
3. No terminal, rode o `docker compose up -d`
4. No IntelliJ, vá em Run → Edit Configurations e aponte o arquivo .env no campo "Environment variables".
5. Rode a aplicação com o botão `Run`
6. API fica em http://localhost:8082/candidaturas


## Endpoints

| Método | URL                            | O que faz                                   |
|--------|--------------------------------|---------------------------------------------|
| POST   | `/candidaturas`                | Cadastra uma candidatura                    |
| GET    | `/candidaturas`                | Lista todas as candidaturas salvas          |
| GET    | `/candidaturas?empresa=Nome`   | Lista as candidaturas de uma empresa        |
| GET    | `/candidaturas/{id}`           | Busca uma candidatura pelo `id`             |
| PUT    | `/candidaturas/{id}`           | Atualiza a candidatura pelo `id`            |
| PATCH  | `/candidaturas/{id}`           | Atualiza só o status da candidatura         |
| DELETE | `/candidaturas/{id}`           | Remove a candidatura pelo `id`              |


## Exemplo de cadastro

`POST /candidaturas`

```json
{
  "empresa": "Accenture",
  "cargo": "Estagiário Java",
  "status": "ENVIADA",
  "dataCandidatura": "2026-12-15",
  "linkVaga": "https://exemplo.com/vaga"
}
```

Status aceitos: `ENVIADA`, `ENTREVISTA`, `REJEITADA`, `APROVADA`.

## Validações e erros

A API valida os dados de entrada e devolve mensagens claras.

| Situação | Status | Resposta |
|---|---|---|
| Campo obrigatório vazio (ex.: empresa) | 400 | `Não é permitido o nome da empresa vazio!` |
| JSON inválido ou status inexistente | 400 | `JSON inválido. Confira o formato dos campos e use um status válido: ENVIADA, ENTREVISTA, REJEITADA ou APROVADA.` |
| Candidatura não encontrada | 404 | `Candidatura não encontrada!` |

## Como rodar os testes

```
.\mvnw test

```

## CI/CD

- **CI:** a cada push e pull request, o GitHub Actions compila o projeto e roda os testes.
- **CD:** a cada merge na `main`, o GitHub Actions gera o jar, monta a imagem Docker e publica no GitHub Container Registry (GHCR).

Para baixar a imagem publicada:

```
docker pull ghcr.io/eduardoxz23r/candidaturas-api:latest
```

Para montar a imagem localmente:

```
.\mvnw clean package
docker build -t candidaturas-api .
```

