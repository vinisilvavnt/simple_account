package com.ppiflutter.classeseobjetos

/*
* criar um sistema básico de contas
* com uma conta corrente e uma conta poupança
* apenas conta corrente ou poupança podem ser instanciadas
* uma conta deve:
*   ter um número da conta (id)
*   conter um saldo (balance)
*   permitir que esse saldo seja atualizado
*       adicionar valores apenas positivos (retorna se operação foi bem sucedida e valor depositado)
*       retirar valores apenas positivos e que sejam compatíveis com o saldo existente (retorna operação bem sucedida e saldo restante)
*   precisa imprimir nome da conta, número e saldo
* uma conta corrente deve conter as mesmas coisas que a conta, e também:
*   um valor retirado de uma conta corrente tem um desconto de 1% do saldo
* uma conta poupança deve conter as mesmas coisas que a conta, e também:
*   um valor adicionado em uma conta poupança deve ser acrescido em 1% do depósito
*   comportamento de rendimento de juros que poderá existir em outras contas no futuro
*       a taxa de juros precisa ser positiva e maior que zero e para conta poupança, aumentar em 0,5% (retorna operação bem sucedida e saldo restante)
* */

fun main() {
    val checkingAccount = CheckingAccount()
    val savingsAccount = SavingsAccount()

    println(
        "$checkingAccount" +
                "\n$savingsAccount"
    )

    println("Depositando 100.0 na conta corrente: ${checkingAccount.deposit(100.0)}")
    println("Sacando 100.0 da conta corrente: ${checkingAccount.withdraw(100.0)}")
    println("Sacando 50.0 da conta corrente: ${checkingAccount.withdraw(50.0)}")

    println("Depositando 100.0 na conta poupança: ${savingsAccount.deposit(100.0)}")
    println("Sacando 100.0 da conta poupança: ${savingsAccount.withdraw(100.0)}")
    println("Conta poupança rendendo juros de 0.5: ${savingsAccount.increase(0.5)}")
    println("Conta poupança rendendo juros de 0.05: ${savingsAccount.increase(0.05)}")
}

abstract class Account {
    companion object {
        private var newId = 0L
    }

    init {
        newId++
    }

    private val id = newId
    protected var balance = 0.0
    protected val errorPair = Pair(false, 0.0)

    open fun deposit(value: Double): Pair<Boolean, Double> {
        return if (value > 0.0) {
            balance += value
            Pair(true, value)
        } else {
            println("Valor precisa ser positivo!")
            errorPair
        }
    }

    open fun withdraw(value: Double): Pair<Boolean, Double> {
        return if (value > 0.0 && balance > value) {
            balance -= value
            Pair(true, balance)
        } else {
            println("Valor precisa ser positivo e saldo precisa ser maior que o valor a ser retirado!")
            errorPair
        }
    }

    override fun toString(): String {
        return "${this.javaClass.simpleName}(id=$id, balance=$balance)"
    }
}

class CheckingAccount : Account() {
    override fun withdraw(value: Double): Pair<Boolean, Double> {
        val withdrawSum = value + (balance * 0.01)
        return if (value > 0.0 && balance > withdrawSum) {
            balance -= withdrawSum
            Pair(true, balance)
        } else {
            println("Valor precisa ser positivo e saldo precisa ser maior que o valor a ser retirado!")
            errorPair
        }
    }
}

class SavingsAccount : Account(), Income {
    override fun deposit(value: Double): Pair<Boolean, Double> {
        return if (value > 0.0) {
            balance += value * 1.01
            Pair(true, value)
        } else {
            println("Valor precisa ser positivo!")
            errorPair
        }
    }

    override fun increase(rate: Double): Pair<Boolean, Double> {
        if (rate > 0.0 && rate == 0.05) {
            balance *= 1 + rate
            return Pair(true, balance)
        } else {
            println("Operação não realizada, taxa de juros incorreta!")
            return errorPair
        }
    }
}

interface Income {
    fun increase(rate: Double): Pair<Boolean, Double>
}