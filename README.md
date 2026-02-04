# SmartSalon API

[![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0-6DB33F?logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apache-maven&logoColor=white)](https://maven.apache.org/)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?logo=postgresql&logoColor=white)](https://www.postgresql.org/)
[![Swagger](https://img.shields.io/badge/Swagger-85EA2D?logo=swagger&logoColor=black)](https://swagger.io/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

API REST para gestão de salão de beleza: cadastro de clientes, serviços, agendamentos e autenticação com JWT.

## Tecnologias

- **Java 17**
- **Spring Boot 4**
- **Spring Security** + **JWT** (Bearer token)
- **Spring Data JPA** + **PostgreSQL**
- **SpringDoc OpenAPI** (Swagger UI)
- **Lombok**
- **Bean Validation**

## Pré-requisitos

- JDK 17+
- Maven 3.8+
- PostgreSQL (ex.: 14+)

## Configuração

1. Crie o banco no PostgreSQL:

```sql
CREATE DATABASE smartsalon;
```

2. Ajuste `src/main/resources/application.properties` se necessário:

| Propriedade | Descrição | Padrão |
|------------|-----------|--------|
| `spring.datasource.url` | URL do PostgreSQL | `jdbc:postgresql://localhost:5432/smartsalon` |
| `spring.datasource.username` | Usuário do banco | `postgres` |
| `spring.datasource.password` | Senha do banco | `1234` |
| `jwt.secret` | Chave para assinar o JWT (mín. 32 caracteres) | — |
| `jwt.expiration-ms` | Validade do token em ms | `86400000` (24h) |
| `app.admin.email` | Email do administrador (login fixo) | `admin@smartsalon.com` |
| `app.admin.password` | Senha do administrador | `admin123` |

## Como rodar

```bash
# Clonar o repositório
git clone https://github.com/SEU_USUARIO/smartsalon-api.git
cd smartsalon-api

# Compilar e executar
./mvnw spring-boot:run
```

Ou com Maven instalado:

```bash
mvn spring-boot:run
```

A API sobe em **http://localhost:8080**.

Na primeira execução, são criados automaticamente os serviços: CORTE, ESCOVA, TINTURA, PROGRESSIVA, PERMANENTE, PENTEADO, MAQUIAGEM, MANICURE, PEDICURE.

## Documentação (Swagger)

- **Swagger UI:** http://localhost:8080/swagger-ui.html  
- **OpenAPI JSON:** http://localhost:8080/v3/api-docs  

Endpoints de autenticação são públicos. Os demais exigem **Bearer token**: faça login (cliente ou admin), copie o `token` da resposta, clique em **Authorize** no Swagger e informe o token (sem a palavra "Bearer").

## Autenticação

### Cadastro de cliente
```http
POST /api/auth/registro
Content-Type: application/json

{
  "nome": "Maria Silva",
  "email": "maria@email.com",
  "telefone": "11999999999",
  "senha": "123456"
}
```

### Login cliente
```http
POST /api/auth/login
Content-Type: application/json

{
  "email": "maria@email.com",
  "senha": "123456"
}
```

### Login administrador (credenciais fixas)
```http
POST /api/auth/admin/login
Content-Type: application/json

{
  "email": "admin@smartsalon.com",
  "senha": "admin123"
}
```

Resposta (exemplo): `token`, `tipo` (Bearer), `id`, `email`, `nome`, `role` (CLIENTE ou ADMIN).

### Uso do token
```http
GET /api/clientes
Authorization: Bearer <seu_token>
```

## Endpoints principais

| Método | Recurso | Descrição |
|--------|---------|-----------|
| POST | `/api/auth/registro` | Cadastrar cliente |
| POST | `/api/auth/login` | Login cliente |
| POST | `/api/auth/admin/login` | Login administrador |
| GET/POST/PUT/DELETE | `/api/clientes` | CRUD de clientes |
| GET/POST | `/api/agendamentos` | Listar e criar agendamentos |
| GET | `/api/agendamentos/{id}` | Buscar agendamento |
| PATCH | `/api/agendamentos/{id}/cancelar` | Cancelar agendamento |

Criar agendamento exige `clienteId`, `servicoId` e `dataHora` (data futura, sem conflito de horário).

## Tratamento de erros

A API retorna erros em JSON padronizado:

```json
{
  "timestamp": "2026-02-04T18:00:00Z",
  "status": 400,
  "error": "Requisição inválida",
  "message": "Descrição do erro",
  "path": "/api/agendamentos",
  "erros": [{"campo": "email", "mensagem": "Email inválido"}]
}
```

Códigos comuns: `400` (validação/regra de negócio), `401` (não autorizado), `403` (acesso negado), `404` (recurso não encontrado), `409` (conflito, ex.: email já cadastrado), `500` (erro interno).

## Estrutura do projeto

```
src/main/java/com/smartsalon/api/
├── config/          # Security, OpenAPI, carregamento de serviços
├── controllers/     # Auth, Clientes, Agendamentos
├── dtos/            # DTOs de request/response
├── entities/        # Clientes, Servico, Agendamento
├── exceptions/       # Exceções e GlobalExceptionHandler
├── repositories/     # JPA
├── security/         # JWT (JwtService, JwtAuthenticationFilter)
└── services/        # Regras de negócio
```

## Licença

Este projeto está sob a licença que você definir (ex.: MIT).
