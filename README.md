# digital-bank-api

Sistema de banco digital completo construído com Spring Boot, cobrindo o ciclo de
vida inteiro de desenvolvimento, como parte da minha formação em engenharia de
software. Este projeto evolui os conceitos explorados em dois repositórios de
estudo anteriores:

- [ApiJava](https://github.com/vitoriaferreirap/ApiJava) — implementação manual de
  um servidor HTTP com sockets, sem framework.
- [BancoDigital](https://github.com/vitoriaferreirap/BancoDigital) — primeira
  modelagem de domínio bancário em Java com Spring Boot e Spring Data JPA.

## Status

🚧 Em desenvolvimento inicial — primeiro endpoint (health-check) funcionando,
modelagem de domínio ainda por vir.

## Tecnologias

- Java 17
- Spring Boot 4.0.7
  - Spring Web — camada de API REST
  - Spring Data JPA — persistência e ORM
  - Spring Boot Test (JUnit + MockMvc) — testes
- Maven — build e gerenciamento de dependências
- PostgreSQL — banco de dados relacional

## Como rodar o projeto

### Pré-requisitos
- Java 17 instalado
- Maven (ou use o Maven Wrapper incluso, sem precisar instalar nada)

### Executando

\`\`\`bash
./mvnw spring-boot:run
\`\`\`

No Windows (PowerShell):

\`\`\`powershell
.\mvnw.cmd spring-boot:run
\`\`\`

## Endpoints disponíveis
- **GET** `/status` (health-check simples — confirma que a API está no ar)

## Roadmap
- [x] Primeiro endpoint com teste unitário (health-check)
- [ ] Modelagem de domínio (contas, clientes, transações)
- [ ] Camada de service com regras de negócio
- [ ] Testes de integração
- [ ] Documentação de API (OpenAPI/Swagger)
- [ ] CI/CD