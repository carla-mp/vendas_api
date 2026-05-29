# Desafio Tecnico - API de Vendas

## Objetivo do Projeto

Esta API REST permite cadastrar e editar vendas com seus respectivos itens. O projeto foi desenvolvido como desafio tecnico usando Spring Boot, PostgreSQL, JPA, validacao de dados e autenticacao via HTTP Basic.

O endpoint principal e `POST /api/vendas`, que cria uma nova venda quando o campo `id` nao e informado e atualiza uma venda existente quando o campo `id` e enviado.

## Tecnologias Utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Spring Security
- Bean Validation
- Lombok
- Maven

## Arquitetura do Projeto

O projeto segue uma organizacao em camadas para separar responsabilidades e manter o codigo simples de entender e evoluir.

- `controller`: recebe requisicoes HTTP, valida entrada e retorna respostas da API.
- `service`: concentra regras de negocio, fluxo de criacao/atualizacao e controle transacional.
- `repository`: acesso ao banco de dados usando Spring Data JPA.
- `entity`: entidades JPA e relacionamento entre `Venda` e `VendaItem`.
- `dto`: objetos de entrada e saida da API, separados em `request` e `response`.
- `mapper`: conversao entre DTOs e entidades.
- `exception`: tratamento global e padronizado de erros.
- `security`: configuracao de autenticacao e autorizacao.

### Estrutura de Diretorios

```text
vendas-api/
├── src/
│   ├── main/
│   │   ├── java/com/carla/vendasapi/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   │   ├── request/
│   │   │   │   └── response/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   ├── mapper/
│   │   │   ├── repository/
│   │   │   ├── security/
│   │   │   ├── service/
│   │   │   └── VendasApiApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/carla/vendasapi/
├── requests.http
├── pom.xml
├── mvnw
└── mvnw.cmd
```

## Como Executar o Projeto

1. Clone o projeto:

```bash
git clone <url-do-repositorio>
cd vendas-api
```

2. Crie o banco PostgreSQL:

```sql
CREATE DATABASE vendas_db;
```

3. Configure o arquivo `src/main/resources/application.properties` conforme seu ambiente local.

4. Gere o build do projeto:

```powershell
.\mvnw.cmd clean install
```

No Linux/macOS:

```bash
./mvnw clean install
```

5. Execute a aplicacao:

```bash
./mvnw spring-boot:run
```

No Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

6. Execute os exemplos do arquivo `requests.http` usando o HTTP Client do IntelliJ.

## Configuracao do Banco de Dados

Banco:

```text
vendas_db
```

Porta:

```text
5432
```

Exemplo de configuracao:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/vendas_db
spring.datasource.username=postgres
spring.datasource.password=postgres

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

## Configuracao da Autenticacao

A API utiliza Basic Authentication.

Credenciais de teste:

```text
Usuario: admin
Senha: admin123
```

Configuracao no `application.properties`:

```properties
app.security.username=admin
app.security.password=admin123
```

O endpoint `POST /api/vendas` exige autenticacao.

## Entrega Extra - Autenticacao em Dois Fatores (2FA)

A API possui uma implementacao simples e simulada de autenticacao em dois fatores para demonstracao tecnica.

Endpoints disponiveis:

- `POST /api/auth/otp`
- `POST /api/auth/validar-otp`

### POST /api/auth/otp

Gera um codigo OTP para o usuario autenticado.

Exemplo de response:

```json
{
  "codigo": "123456",
  "expiraEm": "2026-05-28T22:30:00"
}
```

### POST /api/auth/validar-otp

Valida um codigo OTP gerado anteriormente.

Exemplo de request:

```json
{
  "codigo": "123456"
}
```

Exemplo de response:

```json
{
  "validado": true
}
```

Caracteristicas:

- Codigo OTP numerico de 6 digitos.
- Expiracao de 5 minutos.
- Uso unico.
- Armazenamento temporario em memoria.
- Associacao do codigo ao usuario autenticado atual.
- Implementacao simulada, sem integracao com e-mail, SMS, banco de dados ou servicos externos.

## Auditoria

Como entrega extra, as tabelas de vendas e itens registram dados de auditoria para criacao e atualizacao dos registros.

Campos persistidos em `vendas` e `venda_itens`:

- `criado_em`
- `atualizado_em`
- `criado_por`
- `atualizado_por`

As datas sao preenchidas automaticamente com `@CreationTimestamp` e `@UpdateTimestamp`. Os campos de usuario sao preenchidos a partir do usuario autenticado atual obtido pelo `SecurityContextHolder`.

Quando a operacao e executada por um usuario autenticado, o sistema registra automaticamente o usuario responsavel pela criacao ou alteracao do registro. Com as credenciais de teste, o valor esperado e:

```text
admin
```

Esses campos nao sao expostos nas responses da API para manter o contrato atual do endpoint simples e focado nos dados da venda.

## Endpoint Disponivel

### POST /api/vendas

Cria ou atualiza uma venda.

Comportamento:

- Cria uma nova venda quando `id` nao e informado.
- Atualiza uma venda existente quando `id` e informado.
- Retorna `201 Created` para criacao.
- Retorna `200 OK` para atualizacao.
- Retorna `400 Bad Request` para erros de validacao.
- Retorna `404 Not Found` quando a venda informada nao existe.
- Retorna `401 Unauthorized` quando a autenticacao nao e enviada ou e invalida.

## Exemplo de Request

```http
POST /api/vendas HTTP/1.1
Host: localhost:8080
Authorization: Basic YWRtaW46YWRtaW4xMjM=
Content-Type: application/json
```

```json
{
  "cliente": "Maria Silva",
  "dataVenda": "2026-05-28",
  "valorTotal": 150.00,
  "status": "ABERTA",
  "formaPagamento": "PIX",
  "observacao": "Venda criada pelo HTTP Client",
  "itens": [
    {
      "produtoId": 1,
      "descricaoProduto": "Produto A",
      "quantidade": 2,
      "valorUnitario": 50.00,
      "valorTotal": 100.00
    },
    {
      "produtoId": 2,
      "descricaoProduto": "Produto B",
      "quantidade": 1,
      "valorUnitario": 50.00,
      "valorTotal": 50.00
    }
  ]
}
```

## Exemplo de Response

```json
{
  "id": 1,
  "cliente": "Maria Silva",
  "dataVenda": "2026-05-28",
  "valorTotal": 150.00,
  "status": "ABERTA",
  "formaPagamento": "PIX",
  "observacao": "Venda criada pelo HTTP Client",
  "itens": [
    {
      "id": 1,
      "produtoId": 1,
      "descricaoProduto": "Produto A",
      "quantidade": 2,
      "valorUnitario": 50.00,
      "valorTotal": 100.00
    },
    {
      "id": 2,
      "produtoId": 2,
      "descricaoProduto": "Produto B",
      "quantidade": 1,
      "valorUnitario": 50.00,
      "valorTotal": 50.00
    }
  ]
}
```

## Exemplo de Erro de Validacao

```json
{
  "status": 400,
  "erro": "Erro de validacao",
  "mensagem": "Existem campos invalidos na requisicao.",
  "campos": [
    {
      "campo": "cliente",
      "mensagem": "O cliente e obrigatorio"
    },
    {
      "campo": "itens",
      "mensagem": "A venda deve possuir pelo menos um item"
    }
  ]
}
```

## Testes

O projeto possui o arquivo `requests.http` na raiz com exemplos prontos para execucao no HTTP Client do IntelliJ.

Cenarios disponiveis:

- Criar venda.
- Atualizar venda.
- Testar requisicao sem autenticacao.
- Testar erro de validacao.
- Testar venda inexistente.

Para testar:

1. Execute a aplicacao.
2. Abra o arquivo `requests.http`.
3. Execute primeiro o cenario de criacao.
4. Ajuste os IDs retornados pela API no cenario de atualizacao.
5. Execute os demais cenarios conforme necessario.

## Decisoes Tecnicas

- Endpoint unico para criacao e atualizacao: o desafio usa `POST /api/vendas` como endpoint principal. Quando `id` e nulo, a service cria uma nova venda; quando `id` existe, busca a venda e atualiza seus dados.
- Utilizacao de DTOs: requests e responses nao expoem entidades JPA diretamente, reduzindo acoplamento entre API e persistencia.
- Tratamento global de excecoes: erros de validacao e venda inexistente sao tratados em um ponto central com respostas JSON padronizadas.
- Relacionamento `Venda` e `VendaItem`: uma venda possui varios itens, com `cascade = CascadeType.ALL` e `orphanRemoval = true` para manter os itens consistentes durante criacao e atualizacao.
- Basic Authentication: o endpoint `POST /api/vendas` e protegido pelo Spring Security e exige o header `Authorization` com credenciais HTTP Basic validas. O usuario de teste e criado em memoria a partir das propriedades `app.security.username` e `app.security.password`, e a senha e codificada com `PasswordEncoder` antes de ser registrada no `UserDetailsService`.
- Auditoria: os campos de data/hora usam recursos do Hibernate, enquanto os campos de usuario sao preenchidos em callbacks JPA a partir do contexto de seguranca atual. A solucao fica centralizada em uma classe base para evitar duplicacao entre `Venda` e `VendaItem`.
- Arquitetura em camadas: a separacao entre controller, service, repository, entity, dto, mapper, exception e security mantem o projeto organizado e simples.

## Melhorias Futuras

- Testes automatizados unitarios e de integracao.
- Documentacao OpenAPI/Swagger.
- Autenticacao JWT para cenarios reais de producao.
