# 🎯 Brinquedos RR - API REST de Brinquedos Esportivos

Sistema de gerenciamento de brinquedos esportivos para crianças de até 15 anos, desenvolvido com **Spring Boot**, **Spring Data JPA**, **Spring Security** e **Thymeleaf**.

---

## 📋 Sobre o Projeto

API REST completa com operações CRUD (Create, Read, Update, Delete) para gerenciar um catálogo de brinquedos esportivos. O projeto conta com:

- **API REST** com endpoints CRUD completos
- **Banco de Dados H2** em memória
- **Spring Security** com autenticação Basic Auth (API) e Form Login (Web)
- **Validation Beans** para validação dos dados
- **Thymeleaf** para interface web com Landing Page, Login e Painel
- **JpaRepository** para acesso ao banco de dados

---

## 🛠️ Tecnologias Utilizadas

- Java 17+
- Spring Boot 3.x
- Spring Data JPA
- Spring Security
- Spring Validation (Bean Validation)
- H2 Database
- Thymeleaf
- Maven
- Postman (testes de API)

---

## 📁 Estrutura do Projeto

src/main/java/com/AC04/poo/brinquedos_RR/
├── config/
│   └── SecurityConfig.java
├── controller/
│   ├── BrinquedoController.java
│   └── PageController.java
├── model/
│   └── Brinquedo.java
├── repository/
│   └── BrinquedoRepository.java
└── BrinquedosRrApplication.java

---

## 🗄️ Banco de Dados - Tabela TDS_TB_Brinquedos

| Coluna | Tipo | Validação |
|---|---|---|
| id | Long | Auto-gerado (IDENTITY) |
| nome | String | @NotBlank, @Size(2-100) |
| tipo | String | @NotBlank, @Size(max 50) |
| classificacao | String | @NotBlank, @Size(max 50) |
| tamanho | String | @NotBlank, @Size(max 30) |
| preco | Double | @NotNull, @Positive |
| descricao | String | @Size(max 255) — opcional |
| marca | String | @Size(max 50) — opcional |

---

## 🔐 Spring Security

O projeto utiliza duas cadeias de segurança (SecurityFilterChain):

**API REST (/brinquedos/**):** Autenticação via Basic Auth, somente ADMIN, CSRF desabilitado, sessão Stateless.

**Interface Web:** Landing Page pública, Painel requer USER ou ADMIN, login via Form Login customizado.

### Credenciais de Acesso

| Usuário | Senha | Perfil |
|---|---|---|
| admin | admin123 | ADMIN |
| user | user123 | USER |

---

## 🔗 Repository - JpaRepository

O `BrinquedoRepository` estende `JpaRepository<Brinquedo, Long>`, fornecendo métodos CRUD automáticos: save(), findAll(), findById(), deleteById(), existsById().

Métodos de busca customizados adicionados:
- `findByNomeContainingIgnoreCase(String nome)`
- `findByTipoIgnoreCase(String tipo)`
- `findByMarcaIgnoreCase(String marca)`

O Spring Data JPA gera automaticamente as queries SQL a partir do nome dos métodos.

---

## 🚀 Como Executar

1. Clone o repositório:

2. git clone https://github.com/roanmariotto/brinquedos-RR.git

2. Abra o projeto no IntelliJ IDEA
3. Aguarde o Maven baixar as dependências
4. Execute a classe `BrinquedosRrApplication.java`
5. Acesse:
   - Interface Web: http://localhost:8080
   - API REST: http://localhost:8080/brinquedos
   - Console H2: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:brinquedosdb / User: sa / Senha: vazio)

---

## 📡 Endpoints da API REST

| Método | Endpoint | Descrição | Auth |
|---|---|---|---|
| POST | /brinquedos | Cadastrar brinquedo | ADMIN |
| GET | /brinquedos | Listar todos | ADMIN |
| GET | /brinquedos/{id} | Buscar por ID | ADMIN |
| PUT | /brinquedos/{id} | Atualizar brinquedo | ADMIN |
| DELETE | /brinquedos/{id} | Deletar brinquedo | ADMIN |

### Exemplo de JSON para POST e PUT:
```json
{
    "nome": "Bola de Futebol",
    "tipo": "Esporte Coletivo",
    "classificacao": "Livre",
    "tamanho": "Médio",
    "preco": 89.90,
    "descricao": "Bola oficial tamanho 5",
    "marca": "Nike"
}
```

---

## 🧪 Testes no Postman

Todos os testes foram realizados com Postman usando autenticação Basic Auth (admin/admin123) em localhost:8080.

### 1. POST — Cadastrar Brinquedo
- **Endpoint:** POST /brinquedos
- **Status:** 201 Created

### 2. GET — Listar Todos
- **Endpoint:** GET /brinquedos
- **Status:** 200 OK

### 3. GET — Buscar por ID
- **Endpoint:** GET /brinquedos/1
- **Status:** 200 OK

### 4. PUT — Atualizar Brinquedo
- **Endpoint:** PUT /brinquedos/1
- **Status:** 200 OK

### 5. DELETE — Deletar Brinquedo
- **Endpoint:** DELETE /brinquedos/1
- **Status:** 204 No Content

---

## Autores

**Roan Mariotto** - [@roanmariotto](https://github.com/roanmariotto)

**Rafael Pascarelli - 




## Prints capturados


<img width="1290" height="726" alt="Captura de Tela 2026-05-28 às 10 54 24" src="https://github.com/user-attachments/assets/61157c60-91e6-428d-8bbc-b87d3ff339a1" />

## Testes no postman 

<img width="1164" height="871" alt="Captura de Tela 2026-05-30 às 15 21 08" src="https://github.com/user-attachments/assets/733f125f-de53-4ad7-9208-17bd18d0286c" />

<img width="1164" height="836" alt="Captura de Tela 2026-05-30 às 15 22 41" src="https://github.com/user-attachments/assets/fbcb156f-d3da-4376-825d-d4366e064f6a" />

<img width="1164" height="790" alt="Captura de Tela 2026-05-30 às 15 23 46" src="https://github.com/user-attachments/assets/c3777819-8717-433d-95f6-e0c21292b80e" />

<img width="1155" height="646" alt="Captura de Tela 2026-05-30 às 15 24 51" src="https://github.com/user-attachments/assets/0418dc84-d0e5-47b4-be12-661efe931e17" />








