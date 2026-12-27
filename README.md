# Gerenciador de Contas Bancárias

Aplicação de gerenciamento de contas bancárias desenvolvida em Java, como parte dos meus estudos em Backend.

## Funcionalidades

- Cadastro e consulta de contas.
- Listagem de contas cadastradas.
- Depósitos e saques.
- Validação de dados e operações.
- Persistência de dados em arquivos de texto.
- Recuperação automática das contas salvas.

## Tecnologias e conceitos

- Java
- Programação Orientada a Objetos (POO).
- Encapsulamento e atributos `final`.
- Collections (`ArrayList`).
- Tratamento de exceções.
- Manipulação de arquivos com `java.nio.file`.

## Estrutura do projeto

```text
gerenciador-contas-java/
├── gerenciamento_contas/
│   ├── ArquivoContas.java
│   ├── Conta.java
│   ├── GerenciadorContas.java
│   └── Main.java
└── README.md
```

## Como executar

**Pré-requisito:** JDK instalado.

Os comandos abaixo devem ser executados a partir da pasta raiz do projeto, onde está localizado o README.md.

**1. Compilar:**

```bash
javac gerenciamento_contas/*.java
```

**2. Executar:**

```bash
java gerenciamento_contas.Main
```

## Persistência de dados

Os dados das contas são armazenados no arquivo `contas.txt`, localizado na pasta `gerenciamento_contas`.

Caso o arquivo não exista, a aplicação inicia com uma lista vazia e cadastra contas iniciais. O arquivo é criado automaticamente durante a gravação dos dados.

## Objetivo

Consolidar conhecimentos em Java, orientação a objetos, gerenciamento de dados e persistência em arquivos, por meio do desenvolvimento de uma aplicação prática.
