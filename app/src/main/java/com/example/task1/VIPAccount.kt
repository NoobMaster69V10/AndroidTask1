package com.example.task1

class VIPAccount(accountNumber: String, ownerName: String, val transactionFee: Double = 2.0) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (hasEnoughBalance(totalAmount)) {
            decreaseBalance(totalAmount)
            println("Withdrew $$amount + $$transactionFee fee successfully from VIP account.")
        } else {
            println("Withdrawal failed: Insufficient funds for amount + fee.")
        }
    }
}