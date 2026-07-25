# java-web-layers-api

Sistema de banco digital construído do zero com Spring Boot, como parte da minha
formação em engenharia de software. Este projeto aplica de forma profissional os
conceitos explorados anteriormente em repositorios independentes.

## Status

🚧 Em desenvolvimento inicial — estrutura do projeto configurada, endpoints ainda
não implementados.

## Tecnologias

- Java 17
- Spring Boot 4.0.7
- Spring Web
- Maven

## Como rodar o projeto

### Pré-requisitos
- Java 17 instalado
- Maven (ou use o Maven Wrapper incluso, sem precisar instalar nada)

## Endpoints disponíveis
- **GET** '/status' (validação simples - confirma que API está no ar)

- [x] Primeiro endpoint com teste unitário (health-check)
- [ ] Modelagem de domínio (contas, clientes, transações)
- [ ] Camada de service com regras de negócio
- [ ] Testes de integração
- [ ] Documentação de API (OpenAPI/Swagger)
- [ ] CI/CD

### Executando

\`\`\`bash
./mvnw spring-boot:run
\`\`\`

No Windows (PowerShell):

\`\`\`powershell
.\mvnw.cmd spring-boot:run
\`\`\`

