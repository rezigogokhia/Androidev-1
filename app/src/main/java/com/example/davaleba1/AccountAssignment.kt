package com.example.davaleba1

open class Account(
    val accountNumber: String,
    val ownerName: String
) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposited $$amount successfully. New balance: $$balance")
        } else {
            println("Deposit failed: amount must be positive.")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("Withdrew $$amount successfully. Remaining balance: $$balance")
        } else {
            println("Withdrawal failed: insufficient funds or invalid amount.")
        }
    }

    fun printInfo() {
        println("Account Number: $accountNumber | Owner: $ownerName | Balance: $$balance")
    }
}


class SavingsAccount(accountNumber: String, ownerName: String) :
    Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("Withdrawal limit exceeded. You can only withdraw up to $500 per transaction.")
        } else {
            super.withdraw(amount)
        }
    }
}

class VIPAccount(accountNumber: String, ownerName: String, val transactionFee: Double = 2.0) :
    Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (getBalance() >= totalAmount) {
            println("VIP withdrawal: $$amount + $$transactionFee fee = $$totalAmount total.")
            super.withdraw(totalAmount)
        } else {
            println("Withdrawal failed: insufficient funds (need $$totalAmount).")
        }
    }
}


fun main() {
    val savings = SavingsAccount("S101", "George G.")
    val vip = VIPAccount("V202", "Mariam A.")

    println("\n--- Depositing Funds ---")
    savings.deposit(1000.0)
    vip.deposit(1000.0)

    println("\n--- Testing SavingsAccount Withdrawal ---")
    savings.withdraw(600.0)
    savings.withdraw(400.0)

    println("\n--- Testing VIPAccount Withdrawal ---")
    vip.withdraw(200.0)

    println("\n--- Final Account Info ---")
    savings.printInfo()
    vip.printInfo()
}
