package com.springproject.service;

import com.springproject.model.BankAccount;
import com.springproject.notification.NotificationService;
import com.springproject.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BankService {
    private final AccountRepository accountRepository;
    private final NotificationService notificationService;

    //------------------------------------------------------------------------------------------------------------------------
    //CONSTRUCTOR INJECTION TO INJECT THE ACCOUNT REPOSITORY DEPENDENCY INTO THE BANK SERVICE CLASS.
    //AUTOMATICALLY WILL BE CALLED
    public BankService(AccountRepository accountRepository, NotificationService notificationService) {
        this.accountRepository = accountRepository;
        this.notificationService = notificationService;
    }

    //------------------------------------------------------------------------------------------------------------------------

    //Account Creation Method
    public void createAccount(String accountNumber, String accountHolderName, String accountHolderEmail, BigDecimal initialBalance)
    {
        //IF THE ACCOUNT NUMBER ALREADY EXISTS, THROW AN EXCEPTION

        if(accountRepository.findById(accountNumber).isPresent() || accountRepository.findByEmail(accountHolderEmail).isPresent()) {
            throw new IllegalArgumentException("Account with number " + accountNumber + " or email " + accountHolderEmail + " already exists.");
        }

        var bankAccount = new BankAccount(accountNumber, accountHolderName, accountHolderEmail, initialBalance);
        accountRepository.save(bankAccount);
        notificationService.send("Account created successfully for " + accountHolderName + " with account number " + accountNumber);
    }

    //------------------------------------------------------------------------------------------------------------------------
    //METHOD TO WITHDRAW MONEY FROM AN ACCOUNT
    public void withdraw(String accountNumber, BigDecimal amount) {

        BankAccount account = getAccountByNumber(accountNumber);
        account.withdraw(amount);
        accountRepository.save(account); // Update the account in the repository
        //AMOUNT THAT WAS WITHDRAWN FROM THE ACCOUNT NUMBER IS SENT TO THE NOTIFICATION SERVICE.
        notificationService.send("Withdrew " + amount + " from account number " + accountNumber);
    }
//------------------------------------------------------------------------------------------------------------------------
    //Method to check the balance of an account
    public BigDecimal checkBalance(String accountNumber) {
        return getAccountByNumber(accountNumber).getBalance();
    }
    public List<BankAccount> getAllAccounts() {
        return accountRepository.findAll();
    }

    //------------------------------------------------------------------------------------------------------------------------
    //Method to deposit money into an account
    public void deposit(String accountNumber, BigDecimal amount) {

        BankAccount account = getAccountByNumber(accountNumber);
        account.deposit(amount);
        accountRepository.save(account); // Update the account in the repository
        notificationService.send("Deposited " + amount + " to account number " + accountNumber);
    }

    //------------------------------------------------------------------------------------------------------------------------
    //METHOD TO GET ACCOUNT BY ACCOUNT NUMBER

    private BankAccount getAccountByNumber(String accountNumber) {
        return accountRepository.findById(accountNumber).orElseThrow(()-> new RuntimeException
                ("Account not found with given accountNumber: " + accountNumber));
    }
}
