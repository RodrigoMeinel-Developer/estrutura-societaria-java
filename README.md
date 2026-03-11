# Desafio Técnico - Estrutura Societária

## Descrição

Este projeto foi desenvolvido como uma aplicação Java Console utilizando Maven.

O objetivo é calcular o total dos bens imóveis de uma empresa considerando toda a sua estrutura societária, incluindo sócios pessoa física (CPF) e pessoa jurídica (CNPJ), respeitando as seguintes regras:

- Devem ser considerados sócios diretos e indiretos.
- Uma mesma entidade (CPF ou CNPJ) deve ser contabilizada apenas uma vez por cálculo.
- O sistema deve suportar ciclos societários (exemplo: A → B → A).

## Estrutura do Projeto

model/
- Socio.java
- PessoaFisica.java
- Empresa.java
- Imovel.java

service/
- CalcularPatrimonio.java

- Main.java
- Testes unitários (JUnit 5)

## Abordagem

A estrutura societária foi modelada como um grafo, onde empresas e pessoas são nós e as relações societárias representam conexões entre eles.

Para percorrer a estrutura foi utilizada uma abordagem recursiva equivalente a uma busca em profundidade (DFS), com controle de entidades já visitadas através de um Set<String> contendo CPF ou CNPJ.

Isso garante:
- Evitar contabilização duplicada.
- Prevenir ciclos infinitos.
- Garantir que cada entidade seja considerada apenas uma vez.

## Validações Implementadas

- CPF é obrigatório para Pessoa Física.
- CNPJ é obrigatório para Empresa.
- O valor do imóvel deve ser maior que zero.
- Listas internas são copiadas para ArrayList para evitar problemas com listas imutáveis.

## Como Executar

Executar aplicação:
Rodar a classe org.example.Main pela IDE.

Executar testes:
mvn test

## Tecnologias Utilizadas

- Java 21
- Maven
- JUnit 5

## Considerações Finais

A solução priorizou clareza, organização e correção da regra de negócio, garantindo tratamento adequado para duplicidade e ciclos societários.

O projeto foi desenvolvido como aplicação console conforme solicitado no enunciado.