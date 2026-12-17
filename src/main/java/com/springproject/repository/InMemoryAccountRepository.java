package com.springproject.repository;

import com.springproject.model.BankAccount;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryAccountRepository implements AccountRepository{

    //KEY WISE WWE CAN USE MAP TO STORE THE BANK ACCOUNT OBJECTS IN MEMORY.
    // THE KEY WILL BE THE ACCOUNT NUMBER AND THE VALUE WILL BE THE BANK ACCOUNT OBJECT.
    private final Map<String, BankAccount> accounts = new HashMap<>();


    //Bank Accounts we have to store in the above map. So we have to implement the methods of the AccountRepository interface.
    @Override
    public void save(BankAccount bankAccount) {
        accounts.put(bankAccount.getAccountNumber(), bankAccount);
    }
    @Override
    public Optional<BankAccount> findById(String accountNumber) {
        return Optional.ofNullable(accounts.get(accountNumber));
    }

    @Override
    public List<BankAccount> findAll() {
        return new ArrayList<>(accounts.values());
    }

    @Override
    public List<BankAccount> searchBankAccount(String keywords) {
        return List.of();
    }

    @Override
    public Optional<BankAccount> findByEmail(String email) {
        //CHECKING THE EMAIL IN THE MAP AND RETURNING THE BANK ACCOUNT OBJECT IF FOUND.
       return
        accounts.values().stream()
                .filter(account -> account.getAccountHolderEmail().equals(email))
                .findFirst();




    }
}

