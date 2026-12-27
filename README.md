# Gerenciador de Contas Bancárias

Aplicação de gerenciamento de contas bancárias desenvolvida em Java, com foco na aplicação de conceitos de Programação Orientada a Objetos, manipulação de coleções e persistência de dados em arquivos.

## Sobre o projeto

O Gerenciador de Contas Bancárias é uma aplicação executada via terminal que permite cadastrar e gerenciar contas, realizar depósitos, efetuar saques e consultar informações.

A aplicação utiliza armazenamento em arquivo de texto para preservar os dados entre diferentes execuções, permitindo recuperar as contas previamente cadastradas.

## Funcionalidades

- **Cadastro de contas:** criação de contas com número, titular e saldo inicial.
- **Consulta de contas:** busca de contas pelo número.
- **Listagem:** exibição das contas cadastradas e suas respectivas informações.
- **Depósitos:** adição de valores ao saldo de uma conta.
- **Saques:** retirada de valores, respeitando o saldo disponível.
- **Validação de dados:** prevenção de informações inválidas e operações inconsistentes.
- **Persistência de dados:** armazenamento e recuperação das contas por meio de arquivos de texto.

## Tecnologias e conceitos

- **Java**
- Programação Orientada a Objetos (POO).
- Encapsulamento e modificadores de acesso.
- Construtores e atributos `final`.
- Collections: `ArrayList`.
- Tratamento de exceções (`try-catch`).
- Manipulação de arquivos com `java.nio.file`.
- Leitura e escrita de arquivos.
- Validação de dados e regras de negócio.

## Estrutura do projeto

```text
gerenciador-contas-java/
│
├── gerenciamento_contas/
│   ├── ArquivoContas.java
│   ├── Conta.java
│   ├── GerenciadorContas.java
│   └── Main.java
│
└── README.md
```

## Persistência de dados

A aplicação utiliza um arquivo `contas.txt` para armazenar as informações das contas.

Os dados são registrados em linhas, utilizando o caractere `;` como separador:

```text
010;Vitor;350.0
020;Karol;320.0
030;Carlos;340.0
```

O funcionamento da persistência segue duas etapas:

1. **Carregamento:** a aplicação verifica a existência do arquivo e recupera os dados armazenados.
2. **Armazenamento:** após as operações, as informações atualizadas são gravadas no arquivo.

Caso o arquivo não exista, a aplicação inicia com uma lista vazia e realiza o cadastro das contas iniciais.

## Como executar

### Pré-requisitos

- JDK instalado.
- Terminal ou ambiente de desenvolvimento Java, como o IntelliJ IDEA ou VS Code.

### Compilação

Na pasta raiz do projeto, execute:

```bash
javac gerenciamento_contas/*.java
```

### Execução

```bash
java gerenciamento_contas.Main
```

## Objetivo de aprendizagem

Este projeto foi desenvolvido como parte dos meus estudos em Backend com Java, com o objetivo de consolidar conhecimentos em Programação Orientada a Objetos, gerenciamento de dados, validações, tratamento de exceções e persistência de informações em arquivos.
