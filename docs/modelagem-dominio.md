# Modelagem de Domínio — Digital Bank API

Este documento descreve as entidades principais do sistema, seus atributos,
comportamentos e relacionamentos, servindo como base para a implementação.

## Entidades

- **Cliente**: representa o titular das contas no banco.
- **Conta**: classe base para os tipos de conta oferecidos. Contém os dados e
  comportamentos comuns a qualquer conta (saldo, depósito, saque).
- **ContaCorrente / ContaPoupanca / ContaInvestimento**: especializações de
  `Conta`, cada uma com atributos e regras próprias.
- **Transacao**: registro histórico de uma operação (depósito, saque ou
  transferência) realizada em uma conta.

## Diagrama de classes

```mermaid
classDiagram
    class Cliente {
        +Long id
        +String nome
        +BigDecimal cpf
    }
    class Conta {
        +Long id
        +int num
        +BigDecimal saldo
        +depositar(valor BigDecimal)
        +sacar(valor BigDecimal)
    }
    class ContaCorrente {
        +BigDecimal chequeEspecial
        +sacar(valor BigDecimal)
    }
    class ContaPoupanca {
        +BigDecimal taxa
        +sacar(valor BigDecimal)
    }
    class ContaInvestimento {
        +String perfil
    }
    class Transacao {
        +Long id
        +TipoTransacao tipo
        +BigDecimal valor
        +LocalDate data
        +Conta contaOrigem
        +Conta contaDestino
    }
    class TipoTransacao {
        <<enumeration>>
        DEPOSITO
        SAQUE
        TRANSFERENCIA
    }

    Cliente "1" --> "*" Conta
    Conta "1" --> "*" Transacao
    Conta <|-- ContaCorrente
    Conta <|-- ContaPoupanca
    Conta <|-- ContaInvestimento
    Transacao --> TipoTransacao
```

## Decisões de design

- **Herança em `Conta`**: usada porque os subtipos compartilham atributos e
  comportamento comum (saldo, depositar), mas se diferenciam em atributos
  próprios (ex: `chequeEspecial`) e em como o método `sacar()` se comporta
  (polimorfismo).
- **`Transacao` como classe única (sem herança)**: depósito, saque e
  transferência compartilham os mesmos atributos; a diferença está apenas no
  `tipo` (enum) e em qual lógica é aplicada, não na estrutura de dados.
- **`transferir()` não pertence a `Conta`**: por envolver duas contas ao mesmo
  tempo, essa lógica será implementada na camada de `service`, orquestrando
  `contaOrigem.sacar()` e `contaDestino.depositar()`.