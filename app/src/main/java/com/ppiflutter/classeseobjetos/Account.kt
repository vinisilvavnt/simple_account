package com.ppiflutter.classeseobjetos

/*
* criar um sistema básico de contas
* com uma conta corrente e uma conta poupança
* apenas conta corrente ou poupança podem ser instanciadas
* uma conta deve:
*   ter um número da conta (id)
*   conter um saldo (balance)
*   permitir que esse saldo seja atualizado
*       adicionar valores apenas positivos (retorna operação bem sucedida ou não
*       retirar valores apenas positivos e que sejam compatíveis com o saldo existente (retorna operação bem sucedida ou não
*   precisa imprimir nome da conta, número e saldo
* uma conta corrente deve conter as mesmas coisas que a conta, e também:
*   um valor retirado de uma conta corrente tem um desconto de 1% do saldo
* uma conta poupança deve conter as mesmas coisas que a conta, e também:
*   um valor adicionado em uma conta poupança deve ser acrescido em 1% do depósito
*   comportamento de rendimento de juros que poderá existir em outras contas no futuro
*       a taxa de juros precisa ser positiva e maior que zero e para conta poupança, aumentar em 0,5%
* */

fun main() {
    val checkingAccount = CheckingAccount()
    val savingsAccount = SavingsAccount()

    println(
        "$checkingAccount" +
                "\n$savingsAccount"
    )

//    println(checkingAccount.deposit(100.0))
//    println(checkingAccount.withdraw(100.0))
//    println(checkingAccount.withdraw(50.0))
//    println(checkingAccount)
//
    println(savingsAccount.deposit(100.0))
//    println(savingsAccount.withdraw(100.0))
//    println(savingsAccount)
    savingsAccount.increase(0.5)
    println(savingsAccount)
    savingsAccount.increase(0.05)
    println(savingsAccount)
}

abstract class Account {
    companion object {
        var newId = 0L
    }

    init {
        newId++
    }

    val id = newId
    var balance = 0.0

    open fun deposit(value: Double): Boolean {
        return if (value > 0.0) {
            balance += value
            true
        } else {
            println("Valor precisa ser positivo!")
            false
        }
    }

    open fun withdraw(value: Double): Boolean {
        return if (value > 0.0 && balance > value) {
            balance -= value
            true
        } else {
            println("Valor precisa ser positivo e saldo precisa ser maior que o valor a ser retirado!")
            false
        }
    }

    override fun toString(): String {
        return "${this.javaClass.simpleName}(id=$id, balance=$balance)"
    }
}

class CheckingAccount : Account() {
    override fun withdraw(value: Double): Boolean {
        val withdrawSum = value + (balance * 0.01)
        return if (value > 0.0 && balance > withdrawSum) {
            balance -= withdrawSum
            true
        } else {
            println("Valor precisa ser positivo e saldo precisa ser maior que o valor a ser retirado!")
            false
        }
    }
}

class SavingsAccount : Account(), Income {
    override fun deposit(value: Double): Boolean {
        return if (value > 0.0) {
            balance += value * 1.01
            true
        } else {
            println("Valor precisa ser positivo!")
            false
        }
    }

    override fun increase(rate: Double) {
        if (rate > 0.0 && rate == 0.05) {
            balance *= 1 + rate
        }
    }
}

interface Income {
    fun increase(rate: Double)
}