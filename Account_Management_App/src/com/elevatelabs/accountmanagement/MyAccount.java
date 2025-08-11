package com.elevatelabs.accountmanagement;

import java.util.ArrayList;
import java.util.List;

// Base Account Class
class Account {
    String accountNumber;
    String accountHolderName;
    double balance;
    List<String> transactionHistory;

    // Constructor Overloading
    public Account(String accountNumber, String accountHolderName) {
        this(accountNumber, accountHolderName, 0.0); // calls another constructor
    }

    public Account(String accountNumber, String accountHolderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with balance: ₹" + balance);
    }

    // Deposit Method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add("Deposited: ₹" + amount + " | New Balance: ₹" + balance);
        } 
        else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    // Withdraw Method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdrawn: ₹" + amount + " | New Balance: ₹" + balance);
        } 
        else {
            System.out.println("Invalid withdrawal amount or insufficient balance.");
        }
    }

    // Show Balance
    public void displayBalance() {
        System.out.println("Account Balance: ₹" + balance);
    }

    // Show Transaction History
    public void printTransactionHistory() {
        System.out.println("\nTransaction History for " + accountHolderName + ":");
        for (String transaction : transactionHistory) {
            System.out.println(transaction);
        }
    }
}

// SavingsAccount Class (Inheritance + Method Overriding)
class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accountNumber, String accountHolderName, double initialBalance, double interestRate) {
        super(accountNumber, accountHolderName, initialBalance);
        this.interestRate = interestRate;
    }

    // Overriding withdraw method to limit withdrawals
    @Override
    public void withdraw(double amount) {
        if (amount > 5000) {
            System.out.println("Savings account withdrawal limit exceeded!");
        } 
        else {
            super.withdraw(amount);
        }
    }

    public void addInterest() {
        double interest = balance * (interestRate / 100);
        deposit(interest);
        transactionHistory.add("Interest added: ₹" + interest);
    }
}

// CurrentAccount Class (Inheritance + Method Overriding)
class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, String accountHolderName, double initialBalance, double overdraftLimit) {
        super(accountNumber, accountHolderName, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && (balance + overdraftLimit) >= amount) {
            balance -= amount;
            transactionHistory.add("Withdrawn with overdraft: ₹" + amount + " | New Balance: ₹" + balance);
        } 
        else {
            System.out.println("Overdraft limit exceeded!");
        }
    }
}

// Main Class to Simulate Bank Operations
public class MyAccount {
    public static void main(String[] args) {
        System.out.println("Welcome to State Bank of India");

        // Object Instantiation
        SavingsAccount savings = new SavingsAccount("SBI-SA-001", "Hari Om Kushwaha", 10000, 5);
        CurrentAccount current = new CurrentAccount("SBI-CA-001", "Hari Om Kushwaha", 5000, 2000);

        // Operations on Savings Account
        savings.deposit(2000);
        savings.withdraw(3000);
        savings.addInterest();
        savings.printTransactionHistory();

        // Operations on Current Account
        current.deposit(1500);
        current.withdraw(6000);
        current.withdraw(2000);
        current.printTransactionHistory();
    }
}


