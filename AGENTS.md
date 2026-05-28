# AGENTS.md

## Contexto do Projeto

Este projeto e uma API REST para cadastro e edicao de vendas com itens.

Stack principal:

- Java
- Spring Boot
- PostgreSQL
- Spring Data JPA
- Bean Validation
- Basic Authentication

O endpoint principal do desafio e:

- `POST /api/vendas`

## Objetivo

Manter uma API simples, clara, bem organizada e facil de evoluir, seguindo boas praticas de arquitetura em camadas, Clean Code e principios SOLID.

## Arquitetura Obrigatoria

O projeto deve ser organizado por responsabilidade, usando os seguintes pacotes/camadas:

- `controller`: exposicao dos endpoints REST e tratamento de entrada HTTP.
- `service`: regras de negocio, orquestracao de casos de uso e controle transacional.
- `repository`: acesso a dados com Spring Data JPA.
- `entity`: entidades JPA e relacionamentos do dominio.
- `dto/request`: DTOs usados como entrada da API.
- `dto/response`: DTOs usados como saida da API.
- `mapper`: conversao entre DTOs e entidades.
- `exception`: excecoes customizadas e tratamento global de erros.
- `security`: configuracoes e componentes de autenticacao/autorizacao.
- `config`: configuracoes gerais, quando necessario.

## Regras de Implementacao

- Controllers devem ser finos e nao devem conter logica de negocio.
- Toda regra de negocio deve ficar na camada `service`.
- Toda entrada e saida da API deve usar DTOs.
- Requests devem usar Bean Validation com anotacoes como `@NotNull`, `@NotBlank`, `@Positive`, `@Valid`, entre outras quando aplicavel.
- Erros de validacao devem ser retornados em JSON padronizado.
- O relacionamento entre `Venda` e `VendaItem` deve ser mantido corretamente nas entidades.
- Operacoes que alteram dados devem ser transacionais quando necessario.
- O codigo deve ser simples, claro e direto, evitando abstracoes desnecessarias.
- Nomes de classes, metodos e variaveis devem comunicar a intencao do codigo.
- Evitar duplicacao de regras e estruturas.
- Evitar expor entidades JPA diretamente nos controllers.
- Evitar acoplamento entre camada web e camada de persistencia.

## Vendas e Itens

- Uma venda deve possuir um ou mais itens.
- Cada item deve pertencer a uma venda.
- O relacionamento entre `Venda` e `VendaItem` deve preservar integridade referencial.
- Ao criar ou editar uma venda, os itens devem ser tratados de forma consistente pela camada de servico.
- Valores monetarios devem usar `BigDecimal`.
- Calculos de totais, quando existirem, devem ficar na camada de dominio ou servico, nunca no controller.

## Validacao e Erros

As requests devem ser validadas com Bean Validation.

Erros de validacao devem retornar uma resposta JSON padronizada contendo, no minimo:

- timestamp
- status HTTP
- codigo ou tipo do erro
- mensagem geral
- lista de campos invalidos, quando aplicavel

Exemplo conceitual:

```json
{
  "timestamp": "2026-05-28T10:15:30",
  "status": 400,
  "error": "VALIDATION_ERROR",
  "message": "Dados invalidos na requisicao",
  "fields": [
    {
      "name": "itens[0].quantidade",
      "message": "deve ser maior que zero"
    }
  ]
}
```

## Seguranca

- A API deve usar Basic Authentication.
- Configuracoes de seguranca devem ficar no pacote `security`.
- Credenciais, quando configuraveis, nao devem ser fixadas em codigo de producao.
- Endpoints protegidos devem exigir autenticacao, salvo excecoes documentadas.

## Documentacao de Decisoes Tecnicas

Toda decisao tecnica relevante deve ser documentada.

Exemplos de decisoes que devem ser registradas:

- escolha de estrutura de pacotes;
- estrategia de mapeamento entre DTOs e entidades;
- formato padronizado de erros;
- regras para criacao e edicao de vendas com itens;
- configuracao de seguranca;
- escolhas de relacionamento JPA, cascade e orphan removal.

A documentacao pode ficar em `README.md`, arquivos especificos em `docs/` ou comentarios objetivos no codigo quando a decisao estiver muito proxima da implementacao.

## Boas Praticas Esperadas

- Preferir codigo legivel a codigo excessivamente generico.
- Manter metodos pequenos e com responsabilidade unica.
- Usar injecao de dependencia por construtor.
- Usar `final` em dependencias quando fizer sentido.
- Usar nomes consistentes com o dominio: `Venda`, `VendaItem`, `VendaRequest`, `VendaResponse`, `VendaMapper`, `VendaService`.
- Tratar excecoes de forma centralizada com `@ControllerAdvice`.
- Cobrir regras importantes com testes automatizados quando possivel.
- Manter o projeto compilando e os testes passando apos cada alteracao.

## Regras de Colaboracao

- Podem ser criados, alterados ou removidos arquivos relacionados a implementacao do desafio sem pedir permissao a cada arquivo.
- Quando a tarefa estiver claramente definida, pode executar todas as alteracoes necessarias para conclui-la sem solicitar autorizacao intermediaria.
- Resumos finais devem ser escritos em portugues.
- Ao final de cada tarefa, apresentar:
  - resumo das alteracoes;
  - arquivos criados ou alterados;
  - como testar;
  - sugestao de commit em portugues.
- Nao executar commits automaticamente.
- Primeiro apresentar a sugestao de commit para aprovacao.
- Executar o commit somente apos aprovacao explicita.

## Fluxo de Implementacao

- Antes de iniciar uma implementacao, analisar os requisitos da tarefa.
- Sempre propor a solucao mais simples que atenda ao desafio.
- Sempre verificar se existe codigo semelhante antes de criar novos arquivos.
- Evitar criar classes desnecessarias.
- Manter o projeto o mais simples possivel.
- Seguir o principio YAGNI (You Aren't Gonna Need It).
- Sempre executar compilacao apos alteracoes relevantes.
- Sempre informar possiveis melhorias futuras separadamente da implementacao obrigatoria.
- Em implementacoes, criar primeiro:
  1. DTOs
  2. Entidades
  3. Repositories
  4. Services
  5. Controllers
  6. Tratamento de erros
  7. Seguranca
  8. Testes

## Padrao de Commits

Commits devem seguir Conventional Commits, com descricao em portugues.

Exemplos:

- `feat: criar entidade de venda`
- `feat: implementar endpoint de cadastro de vendas`
- `fix: corrigir validacao de valor total`
- `refactor: reorganizar camada de servico`
- `docs: documentar configuracao do projeto`
- `test: adicionar testes da venda`
- `chore: ajustar configuracao do banco de dados`

## Checklist Antes de Finalizar Alteracoes

- O projeto compila.
- Os testes existentes passam.
- DTOs estao sendo usados na entrada e saida.
- Validacoes foram aplicadas nas requests.
- Controllers nao contem regra de negocio.
- Relacionamento entre venda e itens esta consistente.
- Erros sao retornados em JSON padronizado.
- Decisoes tecnicas relevantes foram documentadas.
