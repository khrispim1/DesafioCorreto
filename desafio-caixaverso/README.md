Dados do Projeto (Desafio CaixaVerso)
---------
- Autor: Fábio Monteiro Chrispim 
- Matrícula C139167-5
- Data: 23/05/2026
- Versão: 1.0.0


Descrição
---------

Este repositório contém a API de um simulador de financiamento construída com Quarkus. O objetivo do projeto é oferecer endpoints para criar e consultar simulações financeiras, persistindo os resultados em memória por meio de Panache/H2.

O projeto foi iniciado a partir do boilerplate oficial do Quarkus (disponível em http://code.quarkus.io/) e inclui extensões que facilitam desenvolvimento, testes e documentação.

Extensões e integrações principais
---------------------------------

- JaCoCo (via extensão Quarkus)
- SmallRye OpenAPI / Swagger UI
- SmallRye Health
- Hibernate ORM com Panache e H2

Pré-requisitos
--------------

- Java 25
- Quarkus
- Base de Dados: H2 Database

Como executar localmente
------------------------

1) Necessário buildar o projeto para baixar as dependências e compilar o código:

```bash
./mvnw clean install
```

2) Rodar em modo de desenvolvimento (hot-reload):

```bash
./mvnw quarkus:dev
```

A aplicação ficará disponível em `http://localhost:8080`. A Dev UI do Quarkus fica em `http://localhost:8080/q/dev/`.


3) Gerar relatório de cobertura JaCoCo

A extensão JaCoCo está presente no projeto; após executar o build de verificação, verifique o relatório HTML em:

```
target/jacoco-report/index.html
```

Endpoints úteis
----------------

- Swagger UI (documentação interativa): `http://localhost:8080/q/swagger-ui/`
- Health: `http://localhost:8080/q/health`
- API base do simulador: `/api/v1/financiamento/simulador`

Padrões adotados
------------------------------

O projeto adota convenções comuns do ecossistema Quarkus:

- Estrutura por camadas: `resource`, `service`, `repository`, `entity`, `dto`, `mapper`.
- Injeção via CDI (`@Inject`).
- Escopo de beans com `@ApplicationScoped` quando aplicável.
- Uso de Panache para simplificar persistência (Hibernate ORM).
