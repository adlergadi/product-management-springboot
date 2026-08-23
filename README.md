# Spring Boot Essentials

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
* Jakarta Validation
* Lombok
* Maven

---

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

O `ProductRepository` representa a camada de acesso aos dados.

Na versão atual do projeto, os produtos são armazenados em memória utilizando um `ArrayList`.

Isso significa que os dados são perdidos quando a aplicação é encerrada.

A utilização de banco de dados será adicionada posteriormente durante a evolução do projeto.

### DTO

O `ProductDto` representa os dados recebidos nas requisições de criação e atualização de produtos.

Ele também utiliza validações para impedir valores inválidos.

### Tratamento de exceções

O projeto possui tratamento global de exceções utilizando `@RestControllerAdvice`.

Atualmente são tratados erros como produtos não encontrados e erros internos da aplicação.

---

# Funcionalidades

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

# Endpoints

Base URL:

```http
/v1/produtos
```

## Listar produtos

```http
GET /v1/produtos
```

Exemplo de resposta:

```json
[
  {
    "id": 1,
    "name": "10 Subject Notebook",
    "price": 25.90,
    "quantity": 30,
    "category": "Notebooks"
  }
]
```

---

## Buscar produto por ID

```http
GET /v1/produtos/{id}
```

Exemplo:

```http
GET /v1/produtos/1
```

---

## Buscar produto pelo nome

```http
GET /v1/produtos/name/{name}
```

Exemplo:

```http
GET /v1/produtos/name/Black Pen
```

---

## Buscar produtos por categoria

```http
GET /v1/produtos/category/{category}
```

Exemplo:

```http
GET /v1/produtos/category/Pens
```

---

## Buscar produtos por faixa de preço

```http
GET /v1/produtos/price?min={valor}&max={valor}
```

Exemplo:

```http
GET /v1/produtos/price?min=2.00&max=10.00
```

---

## Cadastrar produto

```http
POST /v1/produtos
```

Exemplo de requisição:

```json
{
  "name": "Pencil",
  "price": 1.50,
  "quantity": 50,
  "category": "Pencils"
}
```

---

## Atualizar produto

```http
PUT /v1/produtos/{id}
```

Exemplo:

```http
PUT /v1/produtos/1
```

```json
{
  "name": "Updated Notebook",
  "price": 29.90,
  "quantity": 25,
  "category": "Notebooks"
}
```

---

## Excluir produto

```http
DELETE /v1/produtos/{id}
```

Exemplo:

```http
DELETE /v1/produtos/1
```

---

# Validações

Durante o cadastro de produtos são aplicadas algumas validações:

| Campo      | Regra                                      |
| ---------- | ------------------------------------------ |
| `name`     | Não pode estar vazio                       |
| `price`    | Deve ser informado e maior que zero        |
| `quantity` | Deve ser informado e maior ou igual a zero |
| `category` | Não pode estar vazia                       |

---

# Armazenamento atual

Atualmente os produtos são armazenados em memória utilizando uma lista Java.

```java
private final List<ProductEntity> products = new ArrayList<>();
```

Essa implementação foi utilizada propositalmente para facilitar o aprendizado inicial da arquitetura de uma API Spring Boot antes da introdução de um banco de dados.

---

# Próximas evoluções

O projeto será expandido gradualmente conforme o avanço dos estudos.

## Curto prazo

* melhorar o tratamento de exceções;
* adicionar validações às operações de atualização;
* criar testes unitários;
* melhorar a padronização dos endpoints;
* adicionar novas funcionalidades relacionadas ao estoque.

## Médio prazo

* adicionar Spring Data JPA;
* utilizar banco H2 para estudos;
* posteriormente utilizar PostgreSQL;
* criar entidades persistidas no banco;
* implementar consultas utilizando repositories do Spring Data;
* ampliar testes com JUnit e Mockito.

## Longo prazo

* adicionar paginação;
* criar gerenciamento de categorias;
* adicionar movimentações de estoque;
* implementar controle de entrada e saída de produtos;
* registrar histórico de movimentações;
* implementar autenticação e autorização com Spring Security;
* utilizar Docker;
* preparar a aplicação para deploy.

---

# Status do projeto

 **Em desenvolvimento**

Este projeto faz parte dos meus estudos de desenvolvimento backend com Java e Spring Boot e será atualizado conforme novos conceitos forem aprendidos e aplicados.