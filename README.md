# Simulacao_de_API
 # 🚀 Simulação de API CRUD em Java

Projeto desenvolvido com o objetivo de simular o funcionamento de uma API CRUD antes de avançar para uma API real com Spring Boot.

## 🧱 Arquitetura aplicada
O projeto foi estruturado em camadas para simular o fluxo de uma API real:

Main -> Controller -> Service -> Repository

Cada camada possui uma responsabilidade específica:

- **Main:** interação com o usuário e fluxo da aplicação
- **Controller:** recebe as chamadas e direciona o fluxo
- **Service:** aplica regras de negócio e manipulação de dados
- **Repository:** persistência em memória usando `Map`

## 🔥 Funcionalidades
- Criar usuário (`POST`)
- Listar usuários (`GET`)
- Buscar usuário por ID
- Deletar usuário (`DELETE`)

## 🧠 Conceitos aplicados
- Java
- POO
- Arquitetura em camadas
- SOLID (SRP)
- DTO e Model
- CRUD
- Estrutura de dados com `Map`

## 🎯 Objetivo do projeto
Escolhi desenvolver este projeto antes de utilizar Spring Boot para entender profundamente como funciona o fluxo interno de uma API, já que o framework abstrai grande parte dessa infraestrutura para ganho de produtividade em ambientes reais.
