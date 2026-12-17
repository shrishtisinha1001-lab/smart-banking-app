
package com.springproject.model;

import java.math.BigDecimal;

public class BankAccount {

    private final String accountNumber;
    private final String accountHolderName;
    private final String accountHolderEmail;
    private BigDecimal balance;

    // CONSTRUCTOR TO OPEN ACCOUNT
    public BankAccount(String accountNumber, String accountHolderName, String accountHolderEmail, BigDecimal balance) {

        // Initial balance must be zero or greater
        if (balance.signum() < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }

        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.accountHolderEmail = accountHolderEmail;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public String getAccountHolderEmail() {
        return accountHolderEmail;
    }

    public BigDecimal getBalance() {
        return balance;
    }
    // METHOD TO DEPOSIT MONEY
    public void deposit(BigDecimal amount) {

        validateAmount(amount);

        // Add the deposited amount to the existing balance
        balance = balance.add(amount);
    }

    // METHOD TO WITHDRAW MONEY
    public void withdraw(BigDecimal amount) {

        validateAmount(amount);

        // Subtract the withdrawn amount from the existing balance
        balance = balance.subtract(amount);
    }

    // METHOD TO VALIDATE AMOUNT
    private void validateAmount(BigDecimal amount) {

        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be a positive number");
        }
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "accountNumber='" + accountNumber + '\'' +
                ", accountHolderName='" + accountHolderName + '\'' +
                ", accountHolderEmail='" + accountHolderEmail + '\'' +
                ", balance=" + balance +
                '}';
    }
}
