# Product Management API

API REST desenvolvida com **Java e Spring Boot** para estudo dos principais conceitos envolvidos na construção de aplicações backend.

O projeto implementa o gerenciamento de produtos de uma papelaria, permitindo cadastrar, consultar, atualizar e remover produtos, além de realizar pesquisas por nome, categoria e faixa de preço.

> Projeto desenvolvido para fins de estudo e atualmente em evolução.

---

## Objetivo

O objetivo deste projeto é praticar conceitos fundamentais de desenvolvimento backend com Spring Boot, como:

* criação de APIs REST;
* arquitetura em camadas;
* uso de Controllers, Services e Repositories;
* manipulação de requisições HTTP;
* utilização de DTOs;
* validação de dados;
* tratamento de exceções;
* utilização do Lombok;
* manipulação de coleções e Streams;
* organização de projetos Spring Boot.

---

## Tecnologias utilizadas

* Java
* Spring Boot
* Spring Web
* Springdoc OpenAPI (Swagger)
* Jakarta Validation
* Lombok
* Maven

---

## Como executar

### Pré-requisitos

Para executar o projeto, é necessário ter instalado:

- Java
- Maven
- Git

### 1. Clone o repositório

Abra o terminal e execute:

```bash
git clone https://github.com/adlergadi/product-management-springboot.git
```

### 2. Acesse a pasta do projeto

Entre no diretório do projeto:

```bash
cd product-management-springboot
```

### 3. Execute a aplicação

Execute o projeto utilizando o Maven:

```bash
mvn spring-boot:run
```

A aplicação será iniciada por padrão em:

`http://localhost:8080`

## Estrutura do projeto

O projeto está organizado em camadas:

```text
src/main/java/br/com/gadioli/spring_boot_essentials
│
├── controller
│   └── ProductController.java
│
├── database
│   ├── model
│   │   └── ProductEntity.java
│   │
│   └── repository
│       └── ProductRepository.java
│
├── dto
│   └── ProductDto.java
│
├── exception
│   ├── ErrorResponse.java
│   └── NotFoundException.java
│
├── handler
│   └── GlobalExceptionHandler.java
│
├── service
│   └── ProductService.java
│
└── SpringBootEssentialsApplication.java
```

### Controller

O `ProductController` é responsável por receber as requisições HTTP e encaminhá-las para a camada de serviço.

### Service

O `ProductService` concentra as regras de negócio da aplicação, como:

* busca de produtos;
* criação de produtos;
* atualização;
* exclusão;
* filtros por nome, categoria e preço.

### Repository

O `ProductRepository` representa a camada de acesso aos dados. Na versão atual, a persistência é simulada em memória.

### DTO

O `ProductDto` representa os dados recebidos nas requisições de criação e atualização de produtos.

Ele também utiliza validações para impedir valores inválidos.

### Tratamento de exceções

O projeto possui tratamento global de exceções utilizando `@RestControllerAdvice`.

Atualmente são tratados erros como produtos não encontrados e erros internos da aplicação.

---

## Funcionalidades

Atualmente a API permite:

* listar todos os produtos;
* buscar produto pelo ID;
* buscar produto pelo nome;
* buscar produtos por categoria;
* buscar produtos por faixa de preço;
* cadastrar produto;
* atualizar produto;
* excluir produto;
* validar dados enviados pelo usuário;
* retornar mensagens de erro padronizadas.

---

## Documentação da API

A API possui documentação interativa utilizando Swagger/OpenAPI.

Após iniciar a aplicação, acesse:

`http://localhost:8080/swagger-ui/index.html`

## Endpoints

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/v1/products` | Lista todos os produtos |
| GET | `/v1/products/{id}` | Busca produto por ID |
| GET | `/v1/products/name/{name}` | Busca produto por nome |
| GET | `/v1/products/category/{category}` | Busca produtos por categoria |
| GET | `/v1/products/price?min={min}&max={max}` | Busca produtos por faixa de preço |
| POST | `/v1/products` | Cadastra um produto |
| PUT | `/v1/products/{id}` | Atualiza um produto |
| DELETE | `/v1/products/{id}` | Remove um produto |

Para detalhes sobre parâmetros, requisições e respostas, consulte a documentação Swagger.

---

## Validações


Os dados recebidos pela API são submetidos às seguintes validações:

| Campo      | Regra                                      |
| ---------- | ------------------------------------------ |
| `name`     | Não pode estar vazio                       |
| `price`    | Deve ser informado e maior que zero        |
| `quantity` | Deve ser informado e maior ou igual a zero |
| `category` | Não pode estar vazia                       |

---

## Armazenamento atual

Atualmente os produtos são armazenados em memória utilizando uma lista Java.

```java
private final List<ProductEntity> products = new ArrayList<>();
```

Essa implementação foi utilizada propositalmente para facilitar o aprendizado inicial da arquitetura de uma API Spring Boot antes da introdução de um banco de dados.

---

## Próximas evoluções

O projeto será expandido gradualmente conforme o avanço dos estudos.

### Curto prazo

* melhorar o tratamento de exceções;
* adicionar validações às operações de atualização;
* criar testes unitários;
* adicionar novas funcionalidades relacionadas ao estoque.

### Médio prazo

* adicionar Spring Data JPA;
* utilizar banco H2 para estudos;
* posteriormente utilizar PostgreSQL;
* criar entidades persistidas no banco;
* implementar consultas utilizando repositories do Spring Data;
* ampliar testes com JUnit e Mockito.

### Longo prazo

* adicionar paginação;
* criar gerenciamento de categorias;
* adicionar movimentações de estoque;
* implementar controle de entrada e saída de produtos;
* registrar histórico de movimentações;
* implementar autenticação e autorização com Spring Security;
* utilizar Docker;
* preparar a aplicação para deploy.

---

## Status do projeto

 **Em desenvolvimento**

Este projeto faz parte dos meus estudos de desenvolvimento backend com Java e Spring Boot e será atualizado conforme novos conceitos forem aprendidos e aplicados.