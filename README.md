# Notificação Service

[![CI](https://github.com/laissadias/notificacao-service/actions/workflows/ci.yml/badge.svg)](https://github.com/laissadias/notificacao-service/actions/workflows/ci.yml)

Serviço que consome os eventos de doação publicados pelo [doacao-service](https://github.com/laissadias/doacao-service) no RabbitMQ, registra uma notificação para cada fato e as expõe por uma API.

## Como funciona

- Escuta a fila `notificacoes`, ligada ao exchange `doacoes.eventos` pela chave `doacao.*`.
- Para cada evento (`CRIADA`, `RESERVADA` ou `ENTREGUE`), grava uma notificação no seu próprio banco (`notificacoes`).
- É **idempotente**: o mesmo evento recebido duas vezes não gera notificação duplicada (restrição única por tipo e doação).
- Se o serviço ficar fora do ar, as mensagens esperam na fila e são processadas quando ele volta.

## Tecnologias

- JUnit 5 e Mockito, com pipeline no GitHub Actions
- Java 25 e Spring Boot 4
- Spring AMQP (RabbitMQ)
- Spring Data JPA e PostgreSQL

## Como executar

Este serviço sobe junto com os demais pelo Docker Compose do [doacao-service](https://github.com/laissadias/doacao-service). Clone os dois repositórios lado a lado e siga o README de lá.

## Endpoint

| Método | Caminho | Descrição |
|---|---|---|
| GET | `/notificacoes` | Lista as notificações, da mais recente para a mais antiga |

## Próximos passos
- Envio real de e-mail
- Reprocessamento de mensagens com falha (dead-letter queue)