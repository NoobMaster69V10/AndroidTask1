package com.example.task1

open class Account(val accountNumber: String, val ownerName: String) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposited $$amount successfully into account $accountNumber")
        } else {
            println("Deposit amount must be positive.")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("Withdrew $$amount successfully from account $accountNumber")
        } else {
            println("Insufficient funds or invalid amount.")
        }
    }

    fun printInfo() {
        println("Account Info --> Number: $accountNumber | Owner: $ownerName | Balance: $$balance")
    }

    protected fun decreaseBalance(amount: Double) {
        balance -= amount
    }

    protected fun hasEnoughBalance(amount: Double): Boolean {
        return balance >= amount
    }
}