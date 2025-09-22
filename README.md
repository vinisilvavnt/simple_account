# Sistema Básico de Contas Bancárias

## Visão Geral

Criar um sistema básico de contas bancárias com conta corrente e conta poupança para uma aula sobre
classes e objetos em Kotlin.

## Restrições de Instanciação

- Apenas **Conta Corrente** ou **Conta Poupança** podem ser instanciadas
- Não é possível instanciar uma conta genérica

## Interface Comum da Conta (`Conta`)

Toda conta deve implementar:

### Propriedades

- `id: Int` - número da conta
- `saldo: Double` - saldo atual da conta

### Funcionalidades Obrigatórias

1. **Atualização de Saldo**
    - **Depósito**: Adicionar valores apenas positivos
        - **Retorno**: `Boolean` (operação bem-sucedida) e `Double` (valor depositado)
    - **Saque**: Retirar valores apenas positivos e compatíveis com o saldo existente
        - **Retorno**: `Boolean` (operação bem-sucedida) e `Double` (saldo restante)

2. **Exibição de Informações**
    - Imprimir: nome da conta, número da conta e saldo atual

## Conta Corrente (`ContaCorrente`)

**Herda** todas as funcionalidades da interface `Conta` e adiciona:

### Características Específicas

- **Taxa no Saque**: Cada saque sofre um desconto de **1% do valor do saque**

## Conta Poupança (`ContaPoupanca`)

**Herda** todas as funcionalidades da interface `Conta` e adiciona:

### Características Específicas

- **Bônus no Depósito**: Cada depósito recebe um acréscimo de **1% do valor depositado**
- **Sistema de Juros**: Comportamento de rendimento que poderá ser estendido para outras contas no
  futuro

### Funcionalidade de Juros

- **Aplicar Juros**: Aumento do saldo baseado em taxa de juros
    - **Requisitos**: Taxa deve ser positiva e maior que zero
    - **Taxa Padrão**: **0,5%** para conta poupança
    - **Retorno**: `Boolean` (operação bem-sucedida) e `Double` (saldo restante)