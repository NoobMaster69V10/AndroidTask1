package com.example.task1

class SavingsAccount(accountNumber: String, ownerName: String) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("Transaction limit exceeded! Maximum withdrawal is 500 per transaction.")
        } else {
            super.withdraw(amount)
        }
    }
}