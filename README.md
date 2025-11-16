# Projeto CRUD de Pessoas

## Visão Geral
Este projeto implementa um CRUD de Pessoas utilizando uma arquitetura modular em dois módulos Maven:
- **domain**: Contém as entidades, interfaces de repositório e exceções de domínio. Mantém a lógica independente de frameworks.
- **spring**: Implementa a API REST usando Spring Boot, validações, persistência em MongoDB e integração de logging centralizado.

A aplicação expõe endpoints REST para gerenciar registros de pessoas com suporte a paginação, validação e exclusão lógica (soft delete via campo `ativo`).

## Motivação da Implementação
- **Separação de responsabilidades**: O módulo `domain` isola o núcleo de negócio facilitando testes e possível reutilização em outros contextos (CLI, outro framework).
- **Manutenibilidade**: A divisão clara diminui acoplamento e torna refactors mais seguros.
- **Escalabilidade futura**: A API pode evoluir para incluir outros agregados de domínio sem poluir regras básicas.
- **Observabilidade**: Integração com Graylog + OpenSearch para centralizar logs estruturados (via `logback-gelf`).
- **Consistência de dados**: Soft delete evita perda permanente e permite auditoria futura.

## Stack Tecnológica
- Java 21
- Spring Boot 3.x (Web, Validation, Data MongoDB)
- MongoDB (persistência)
- Graylog + OpenSearch (logs e busca)
- Docker Compose para orquestração dos serviços externos
- Maven (multi-módulo)

## Arquitetura
```
crud (pom agregador)
├── domain
│   ├── Pessoa (record)
│   ├── PessoaRepository (interface)
│   └── PessoaNotFoundException
└── spring
    ├── Controller (PessoaController + ControllerAdvice)
    ├── DTOs (PessoaRequest, PessoaResponse, ErrorResponse)
    ├── Implementação de Repositório (PessoaRepositoryImpl)
    ├── Adaptadores Mongo (PessoaMongo, PessoaRepositoryMongo)
    └── Configuração de logging (logback-spring.xml)
```
Fluxo: Controller → DTO Request → Domain → RepositoryImpl → MongoRepository → Persistência. Retorno faz o caminho inverso convertendo Domain → DTO Response.

## Endpoints
| Método | Rota              | Descrição                              | Exemplo de Corpo |
|--------|-------------------|----------------------------------------|------------------|
| GET    | `/pessoas?page=0&size=10` | Lista paginada de pessoas ativas    | - |
| GET    | `/pessoas/{id}`   | Busca pessoa por id                    | - |
| POST   | `/pessoas`        | Cria nova pessoa                       | `{ "nome": "Fulano", "dataNascimento": "1990-01-01" }` |
| PUT    | `/pessoas/{id}`   | Atualiza pessoa existente               | `{ "nome": "Fulano Atualizado", "dataNascimento": "1990-01-01" }` |
| DELETE | `/pessoas/{id}`   | Marca pessoa como inativa (soft delete) | - |

### Regras
- `nome` e `dataNascimento` são obrigatórios (validação @NotBlank).
- Exclusão não remove documento; apenas seta `ativo=false`.
- Apenas registros com `ativo=true` são retornados nos GET.

## Executando o Projeto
### Pré-requisitos
- Docker / Docker Compose
- Java 21 instalado
- Maven 3.9+

### Subindo infraestrutura (MongoDB, OpenSearch, Graylog)
```bash
docker compose up -d
```
Graylog ficará acessível em http://localhost:9000 (primeiro acesso pode demorar alguns segundos). MongoDB exposto na porta 27017.

### Rodando a API
Dentro da pasta raiz do projeto:
```bash
mvn clean install
cd spring
mvn spring-boot:run
```
API disponível em: http://localhost:8080

### Teste rápido
```bash
curl -X POST http://localhost:8080/pessoas \
  -H 'Content-Type: application/json' \
  -d '{"nome":"Alice","dataNascimento":"1995-05-10"}'
```

## Logging Centralizado
O `logback-spring.xml` configura saída GELF para Graylog usando a biblioteca `logback-gelf`. Erros de validação e exceções são tratados por `ControllerAdvice`, gerando `ErrorResponse` estruturado.

## Estratégia de Persistência
- Documento `PessoaMongo` no collection `pessoas` reflete o record de domínio.
- Conversões estáticas garantem separação (Mapper manual simples).
- Soft delete mantém histórico e permite futura restauração.


## Motivos das Decisões Principais
- Uso de records para imutabilidade e concisão de modelo de domínio.
- Interface `PessoaRepository` para permitir novas implementações (ex: cache, outro banco).
- DTOs isolam o domínio de preocupações de transporte (validação, serialização).
- Soft delete adotado para evitar perda acidental e facilitar auditoria.
- Graylog escolhido para centralizar logs e facilitar troubleshooting em produção.


