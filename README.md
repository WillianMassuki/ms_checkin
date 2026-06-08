# ms_checkin

Microserviço responsável pelo gerenciamento de check-in de passageiros, desenvolvido com Spring Boot, utilizando arquitetura baseada em microsserviços.

## Tecnologias Utilizadas

- Java 17
- Spring Boot 4.0.6
- Spring Web
- Spring Data JPA
- PostgreSQL
- SpringDoc OpenAPI (Swagger)
- Maven
- H2 Database (Testes)

## Dependências Principais

| Dependência | Finalidade |
|------------|------------|
| Spring Boot Starter Web | Criação de APIs REST |
| Spring Boot Starter Data JPA | Persistência de dados |
| PostgreSQL Driver | Conexão com banco PostgreSQL |
| SpringDoc OpenAPI | Documentação da API |
| Spring Boot DevTools | Hot Reload durante desenvolvimento |
| Spring Boot Starter Test | Testes unitários e integração |
| H2 Database | Banco em memória para testes |

## Pré-requisitos

Antes de executar a aplicação, certifique-se de possuir:

- Java 17 ou superior
- Maven 3.9+
- PostgreSQL 15+ (ou compatível)

## Configuração do Banco de Dados

Exemplo de configuração no arquivo `application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/checkin_db
    username: postgres
    password: 1234

  jpa:
    hibernate:
      ddl-auto: update

    show-sql: true

    properties:
      hibernate:
        format_sql: true

Criando o Banco
CREATE DATABASE checkin_db;
Executando a Aplicação
Clonar o projeto
git clone <url-do-repositorio>
cd ms_checkin
Compilar o projeto
mvn clean install
Executar a aplicação
mvn spring-boot:run

Ou:

java -jar target/ms_checkin-0.0.1-SNAPSHOT.jar
Documentação da API

Após iniciar a aplicação, a documentação Swagger estará disponível em:

http://localhost:8080/swagger-ui.html

ou

http://localhost:8080/swagger-ui/index.html

Especificação OpenAPI:

http://localhost:8080/v3/api-docs
Estrutura Sugerida do Projeto
src
├── main
│   ├── java
│   │   └── br/com/ms_checkin
│   │       ├── controller
│   │       ├── service
│   │       ├── repository
│   │       ├── model
│   │       ├── dto
│   │       └── config
│   └── resources
│       ├── application.yml
│       └── data.sql
│
└── test
    └── java
Endpoints

Os endpoints serão documentados automaticamente pelo Swagger conforme forem implementados.

Exemplo:

Método	Endpoint	Descrição
GET	/checkins	Listar check-ins
GET	/checkins/{id}	Buscar check-in por ID
POST	/checkins	Realizar check-in
PUT	/checkins/{id}	Atualizar check-in
DELETE	/checkins/{id}	Cancelar check-in
Testes

Executar todos os testes:

mvn test
Build

Gerar pacote da aplicação:

mvn clean package

Arquivo gerado:

target/ms_checkin-0.0.1-SNAPSHOT.jar
Ambiente de Desenvolvimento

O projeto utiliza:

Spring Boot DevTools para reinicialização automática.
H2 Database para testes automatizados.
PostgreSQL para ambientes de desenvolvimento e produção.
