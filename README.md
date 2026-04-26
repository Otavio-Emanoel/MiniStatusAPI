# MiniStatus API

MiniStatus API é uma API REST simples desenvolvida em Java com Spring Boot para monitoramento de serviços web.

A aplicação permite cadastrar URLs de sites ou APIs, executar verificações manuais para saber se o serviço está online, salvar o histórico dessas verificações e calcular a porcentagem de uptime de cada serviço cadastrado.

## Objetivo do projeto

O objetivo deste projeto é praticar o desenvolvimento de APIs REST com Java e Spring Boot, aplicando conceitos como:

- Criação de endpoints REST
- Organização em camadas
- Persistência de dados com JPA
- Relacionamento entre entidades
- Validação de dados
- Consumo de URLs externas
- Cálculo de uptime
- Histórico de verificações

Este projeto foi desenvolvido com foco em aprendizado e portfólio backend.

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Jakarta Validation
- Maven

## Funcionalidades

- Cadastro de serviços web
- Listagem de serviços cadastrados
- Busca de serviço por ID
- Remoção de serviço
- Verificação manual de status de um serviço
- Registro do histórico de verificações
- Cálculo de uptime com base nos checks realizados

## Como funciona

Um serviço é cadastrado informando um nome e uma URL.

Depois disso, é possível executar um check manual. A API faz uma requisição HTTP para a URL cadastrada, mede o tempo de resposta e salva o resultado no banco de dados.

Cada verificação pode retornar:

- `UP`: quando o serviço responde com status HTTP de sucesso ou redirecionamento
- `DOWN`: quando o serviço retorna erro, demora demais ou não responde

Com base no histórico de verificações, a API calcula a porcentagem de uptime do serviço.

## Endpoints

### Criar um serviço

```http
POST /services
````

Exemplo de body:

```json
{
  "name": "Includy",
  "url": "https://includy.vercel.app"
}
```

---

### Listar serviços

```http
GET /services
```

---

### Buscar serviço por ID

```http
GET /services/{id}
```

---

### Deletar serviço

```http
DELETE /services/{id}
```

---

### Verificar status de um serviço

```http
POST /services/{id}/check
```

Exemplo de resposta:

```json
{
  "id": 1,
  "status": "UP",
  "statusCode": 200,
  "responseTimeMs": 180,
  "errorMessage": null,
  "checkedAt": "2026-04-26T19:30:00"
}
```

---

### Listar histórico de verificações

```http
GET /services/{id}/checks
```

---

### Ver uptime de um serviço

```http
GET /services/{id}/uptime
```

Exemplo de resposta:

```json
{
  "serviceName": "Includy",
  "totalChecks": 10,
  "upChecks": 8,
  "downChecks": 2,
  "uptimePercentage": 80.0
}
```

## Estrutura do projeto

```txt
src/main/java/com/otavio/ministatus/
  controller/
    MonitoredServiceController.java

  dto/
    CreateServiceRequest.java
    UptimeResponse.java

  entity/
    MonitoredService.java
    ServiceCheck.java
    CheckStatus.java

  repository/
    MonitoredServiceRepository.java
    ServiceCheckRepository.java

  service/
    MonitoredServiceService.java
    ServiceCheckService.java

  MiniStatusApplication.java
```

## Banco de dados

O projeto utiliza H2 Database para facilitar o desenvolvimento local.

As principais entidades são:

### MonitoredService

Representa um serviço monitorado.

Campos principais:

* `id`
* `name`
* `url`
* `createdAt`

### ServiceCheck

Representa uma verificação feita em um serviço.

Campos principais:

* `id`
* `status`
* `statusCode`
* `responseTimeMs`
* `errorMessage`
* `checkedAt`
* `service`

## Como executar

Clone o repositório:

```bash
git clone https://github.com/Otavio-Emanoel/MiniStatusAPI.git
```

Entre na pasta do projeto:

```bash
cd MiniStatusAPI
```

Execute a aplicação:

```bash
mvn spring-boot:run
```

A API ficará disponível em:

```txt
http://localhost:3333
```

## Console do H2

Durante o desenvolvimento, é possível acessar o banco H2 em:

```txt
http://localhost:3333/h2-console
```

Configuração padrão:

```txt
JDBC URL: jdbc:h2:file:./data/ministatus
User: sa
Password:
```

## Exemplo de uso

Criando um serviço:

```bash
curl -X POST http://localhost:3333/services \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Google",
    "url": "https://google.com"
  }'
```

Executando uma verificação:

```bash
curl -X POST http://localhost:3333/services/1/check
```

Consultando o uptime:

```bash
curl http://localhost:3333/services/1/uptime
```

## Possíveis melhorias futuras

* Adicionar atualização de serviços
* Adicionar documentação com Swagger/OpenAPI
* Criar tratamento global de erros
* Adicionar autenticação
* Criar checks automáticos com agendamento
* Adicionar Docker
* Adicionar testes automatizados
* Adicionar suporte a PostgreSQL

## Autor

Desenvolvido por Otavio Emanoel.

Projeto criado para estudo, prática de backend com Java.
